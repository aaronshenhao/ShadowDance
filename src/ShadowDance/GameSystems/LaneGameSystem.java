package ShadowDance.GameSystems;

import ShadowDance.Config.*;
import ShadowDance.Entities.*;

import ShadowDance.GameManager;
import bagel.Image;
import bagel.Input;

import java.io.FileReader;
import java.util.*;

public class LaneGameSystem extends GameSystem {
    private final static int LANE_CENTER_Y_POS = 384;
    private final static int NOTE_START_Y_POS = 100;
    private final int DEFAULT_NOTE_SPEED = 2;

    private final static int PERFECT_MAX_DIST = 15;
    private final static int GOOD_MAX_DIST = 50;
    private final static int BAD_MAX_DIST = 100;
    private final static int SPECIAL_MAX_DIST = 50;

    private final static int SPEED_UP_SLOW_DOWN_SCORE = 15;

    private final HashMap<String, Lane> lanes;

    private final PriorityQueue<Note> queuedNotes;

    private int speedOffset = 1;

    public LaneGameSystem(GameManager gameManager) {
        super(gameManager);
        queuedNotes = gameManager.getQueuedNotes();
        lanes = gameManager.getLanes();
        loadLevel();
    }

    public void update(Input input) {
        handleInput(input);
        addQueuedNotes();

        // TODO: Refactor, delegate out of bounds, rendering and updates(?) to dedicated system
        for (Lane lane : lanes.values()) {
            lane.update();
            for (Note note : lane.getNotes()) {
                note.update();
            }
            checkOutOfBounds(lane);
        }
        render();
    }

    /**
     * Adds (activate) queued notes into their associated lane when it reaches their turn.
     */
    private void addQueuedNotes() {
        int currentFrame = gameManager.getFrame();
        while (true) {
            Note note = queuedNotes.peek();
            // Break if no queued notes or if next queued note is scheduled in a later frame
            if (note == null || note.getFrame() > currentFrame) {
                break;
            }

            // Adjust speed to match current speed offset
            note.setSpeed(DEFAULT_NOTE_SPEED + speedOffset);

            // Remove from queued notes and activate note
            lanes.get(note.getLaneType()).addNote(queuedNotes.poll());
        }

    }

    public void handleInput(Input input) {
        for (LaneConfig lane : LaneConfig.values()) {
            // Don't try and get lanes that aren't in the current level
            if (!lanes.containsKey(lane.getLaneType())) {
                continue;
            }

            // Check keys associated with each lane
            if (input.wasPressed(lane.getBoundKey())) {
                lanePress(lanes.get(lane.getLaneType()));
            } else if (input.wasReleased(lane.getBoundKey())) {
                laneRelease(lanes.get(lane.getLaneType()));
            }
        }
    }

    /**
     * Calculates the score when a user presses a key for a lane. Also activates held notes in lanes.
     *
     * @param lane
     */
    private void lanePress(Lane lane) {
        // Get the note
        Note note = lane.peek();

        if (note == null) {
            updateScore(null);
        } else if (note instanceof HoldNote) {
            // Handle the ShadowDance.ShadowDance.Entities.HoldNote press and update the score from the returned distance
            // Activate hold note.
            updateScore(handleHoldNote(lane, (HoldNote) note));
        } else {
            // Remove note from lane
            lane.pop();
            if (note.isSpecial()) {
                // Handle special note effects
                handleSpecialNote(lane, note);
            } else {
                // Calculate distance of normal note from target and update the score
                updateScore(calculateNoteDist(lane, note));
            }
        }
    }

    private void handleSpecialNote(Lane lane, Note note) {
        // Check if within range of target, otherwise nothing happens
        if (calculateNoteDist(lane, note) > SPECIAL_MAX_DIST) {
            return;
        }

        // Apply special note effects
        switch (note.getType()) {
            case "Bomb":
                // Clear all notes
                lane.clear();
                gameManager.displayMessage("ShadowDance.ShadowDance.Entities.Lane Clear");
                break;
            case "DoubleScore":
                gameManager.doubleScore();
                gameManager.displayMessage("Double Score");
                break;
            case "SpeedUp":
                handleSpeedUp();
                break;
            case "SlowDown":
                handleSlowDown();
                break;
        }
    }

    private void handleSpeedUp() {
        gameManager.displayMessage("Speed Up");
        gameManager.incScore(SPEED_UP_SLOW_DOWN_SCORE);
        speedOffset += 1;
        applySpeedOffset();
    }

    private void handleSlowDown() {
        gameManager.displayMessage("Slow Down");
        gameManager.incScore(SPEED_UP_SLOW_DOWN_SCORE);
        speedOffset -= 1;
        // Make sure speed doesn't reach 0 or else notes won't move
        speedOffset = Math.max(1, speedOffset);
        applySpeedOffset();
    }

    /**
     * Applies speed offset to all active notes.
     */
    private void applySpeedOffset() {
        for (Lane lane : lanes.values()) {
            for (Note note : lane.getNotes()) {
                note.setSpeed(DEFAULT_NOTE_SPEED + speedOffset);
            }
        }
    }

    /**
     * Calculates the score of held notes upon release and deactivate held notes in lane.
     *
     * @param lane
     */
    private void laneRelease(Lane lane) {
        HoldNote note = lane.getActiveHoldNote();
        if (lane.getActiveHoldNote() != null) {
            // Handle the ShadowDance.ShadowDance.Entities.HoldNote release and calculate the score from the returned distance
            updateScore(releaseHoldNote(lane, note));
        }
    }

    /**
     * Updates the game's score based on the note's distance from the target.
     * Null distance means that there weren't any notes, which counts as a miss.
     *
     * @param dist
     */
    private void updateScore(Double dist) {
        if (dist == null || dist > BAD_MAX_DIST) {
            gameManager.updateScore(ScoreLabel.MISS);
        } else if (dist > GOOD_MAX_DIST) {
            gameManager.updateScore(ScoreLabel.BAD);
        } else if (dist > PERFECT_MAX_DIST) {
            gameManager.updateScore(ScoreLabel.GOOD);
        } else {
            gameManager.updateScore(ScoreLabel.PERFECT);
        }
    }

    /**
     * Returns the distance between the pressed note and the target.
     *
     * @return The distance from the pressed note from the target.
     */
    private double calculateNoteDist(Lane lane, Note note) {
        return Math.abs(lane.getTargetY() - note.getY());
    }

    /**
     * Returns the distance between the pressed hold note and the target. Also sets held note in lane.
     *
     * @return The distance from the pressed note from the target.
     */
    private double handleHoldNote(Lane lane, HoldNote note) {
        lane.holdNote(note);
        return Math.abs(lane.getTargetY() - note.getYStart());
    }

    /**
     * Returns the distance between the released hold note and the target. Also resets held note in lane.
     *
     * @return The distance from the released note from the target.
     */
    private double releaseHoldNote(Lane lane, HoldNote note) {
        // Reset the held note in the lane.
        lane.unholdNote();
        // Remove the note from the lane
        lane.clear();
        return Math.abs(lane.getTargetY() - note.getYEnd());
    }

    /**
     * Check for notes going out of bounds, and apply penalty.
     */
    private void checkOutOfBounds(Lane lane) {
        // Account for potentially more than one note going out of bounds at once, at high note speeds.
        while (true) {
            Note lowestNote = lane.peek();
            if (lowestNote == null || lowestNote.getY() < gameManager.getWindowHeight()) {
                break;
            }
            // Remove out of bounds notes
            lane.pop();

            // Apply miss to non-special notes
            if (!lowestNote.isSpecial()) {
                gameManager.updateScore(ScoreLabel.MISS);
            }
        }
    }

    /**
     * Method used to read file and create objects (you can change
     * this method as you wish).
     */
    public void loadLevel() {
        try (Scanner scanner = new Scanner(new FileReader(gameManager.getWorldFilePath()))) {
            while (scanner.hasNextLine()) {
                String[] row = scanner.nextLine().split(",");
                if (row[0].equals("ShadowDance.ShadowDance.Entities.Lane")) {
                    addLane(row[1], Integer.parseInt(row[2]));
                } else {
                    addNote(row[0], row[1], Integer.parseInt(row[2]));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Adds a new lane to the lane list.
     */
    public void addLane(String type, int xPos) {
        final Image laneSprite = LaneConfig.getSprite(type);

        lanes.put(type, new Lane(type, laneSprite, xPos, LANE_CENTER_Y_POS));
    }

    /**
     * Adds a new note to the note queue.
     */
    private void addNote(String laneType, String noteType, int frame) {
        final Image noteSprite;

        // Check if note is assigned to "Any" lane (in ShadowDance.ShadowDance.Config.NoteConfig)
        if (Objects.equals(noteType, "Bomb")) {
            noteSprite = NoteConfig.getSprite("Any", noteType);
        } else {
            noteSprite = NoteConfig.getSprite(laneType, noteType);
        }

        Lane lane = lanes.get(laneType);
        int x = (int) lane.getX();

        // Initialize normal, hold or special notes and add to queue
        switch (noteType) {
            case "Normal":
                queuedNotes.add(new Note(noteType, false, laneType, noteSprite, frame, x,
                        NOTE_START_Y_POS, DEFAULT_NOTE_SPEED));
                break;
            case "Hold":
                queuedNotes.add(new HoldNote(noteType, false, laneType, noteSprite, frame, x,
                        NOTE_START_Y_POS, DEFAULT_NOTE_SPEED));
                break;
            case "Bomb":
            case "DoubleScore":
            case "SpeedUp":
            case "SlowDown":
                queuedNotes.add(new Note(noteType, true, laneType, noteSprite, frame, x,
                        NOTE_START_Y_POS, DEFAULT_NOTE_SPEED));
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + noteType);
        }
    }

    private void reset() {
        lanes.clear();
    }

    public void render() {
        for (Lane lane : lanes.values()) {
            lane.render();
            for (Note note : lane.getNotes()) {
                note.render();
            }
        }
    }
}
