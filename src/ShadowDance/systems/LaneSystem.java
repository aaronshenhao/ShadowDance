package ShadowDance.systems;

import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.LaneComponent;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.NoteComponent;
import ShadowDance.config.*;
import ShadowDance.entities.*;

import ShadowDance.GameManager;
import ShadowDance.util.Vector2D;
import bagel.Input;
import bagel.Keys;

import java.sql.SQLOutput;
import java.util.HashMap;

/**
 * This system handles the interaction between player and notes. Notes can be missed by either pressing a key on an
 * empty lane, letting a note go out of bounds, or being too far off a note. It also updates the score and handles
 * any special note effects. This system should be called after only once all notes are loaded.
 */
public class LaneSystem extends GameSystem {
    private final static int HALF_NOTE_HEIGHT = 82;

    private final static int PERFECT_MAX_DIST = 15;
    private final static int GOOD_MAX_DIST = 50;
    private final static int BAD_MAX_DIST = 100;
    private final static int SPECIAL_MAX_DIST = 50;

    private final static int SPEED_UP_SLOW_DOWN_SCORE = 15;

    private final TrackedEntitiesSet lanes;
    private final HashMap<String, Entity> laneTypeMap = new HashMap<>();

    /**
     * Initializes the system.
     * @param gameManager
     */
    public LaneSystem(GameManager gameManager) {
        super(gameManager);
        lanes = entityManager.trackEntitiesWith(LaneComponent.class);

        // Create a mapping to quickly look up a lane entity from its lane type
        for (Entity lane : lanes) {
            LaneComponent laneComponent = lane.getComponent(LaneComponent.class);
            laneTypeMap.put(laneComponent.getType(), lane);
        }
    }

    /**
     * Checks if any notes have gone out of bounds and handle valid key presses. It will also check whether if the
     * lanes are empty.
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        handleInput(input);

        // Detect out of bounds, and also check game status
        boolean isActive = false;
        for (Entity lane : lanes) {
            LaneComponent laneComponent = lane.getComponent(LaneComponent.class);
            checkOutOfBounds(lane);
            if (!laneComponent.getNotes().isEmpty()) {
                isActive = true;
            }
        }
        gameManager.setHasActiveNotes(isActive);
    }


    private void handleInput(Input input) {
        for (LaneConfig laneConfig : LaneConfig.values()) {
            // Don't try and get lanes that aren't in the current level
            if (!laneTypeMap.containsKey(laneConfig.getLaneType())) {
                continue;
            }

            // Check keys associated with each lane
            if (input.wasPressed(laneConfig.getBoundKey())) {
                lanePress(laneTypeMap.get(laneConfig.getLaneType()));
            } else if (input.wasReleased(laneConfig.getBoundKey())) {
                laneRelease(laneTypeMap.get(laneConfig.getLaneType()));
            }
        }
    }

    /**
     * Calculates the score when a user presses a key for a lane. Also activates held notes in lanes.
     *
     * @param lane
     */
    private void lanePress(Entity lane) {
        // Get the note
        LaneComponent laneComponent = lane.getComponent(LaneComponent.class);
        Entity note = laneComponent.peek();

        // No notes pressed
        if (note == null) {
            updateScore(null);
            return;
        }

        NoteComponent noteComponent = note.getComponent(NoteComponent.class);
        // Handle hold notes
        if (noteComponent.getType().equals("Hold")) {
            handleHoldNote(laneComponent, note, noteComponent);
            return;
        }

        // Remove note from lane and entity manager
        laneComponent.dequeue();
        entityManager.removeEntity(note);

        if (noteComponent.isSpecial()) {
            // Handle special note effects
            handleSpecialNote(laneComponent, note, noteComponent);
        } else {
            // Calculate distance of normal note from target and update the score
            updateScore(calculateNoteDist(laneComponent, note));
        }
    }

    /**
     * Calculates the score of held notes upon release and deactivate held notes in lane.
     *
     * @param lane
     */
    private void laneRelease(Entity lane) {
        LaneComponent laneComponent = lane.getComponent(LaneComponent.class);
        Entity note = laneComponent.getActiveHoldNote();
        if (note != null) {
            // Release the note and remove from lane and entity manager
            laneComponent.unsetHoldNote();
            laneComponent.dequeue();
            entityManager.removeEntity(note);

            // Update score based on the distance
            double noteY = note.getY() - HALF_NOTE_HEIGHT;
            updateScore(Math.abs(laneComponent.getTargetY() - noteY));
        }
    }


    private void handleHoldNote(LaneComponent laneComponent, Entity note, NoteComponent noteComponent) {
        // Start holding note and update score based on distance to start.
        laneComponent.setHoldNote(note);
        double noteY = note.getY() + HALF_NOTE_HEIGHT;
        updateScore(Math.abs(laneComponent.getTargetY() - noteY));
    }

    private void handleSpecialNote(LaneComponent laneComponent, Entity note, NoteComponent noteComponent) {
        // Check if within range of target, otherwise nothing happens
        if (calculateNoteDist(laneComponent, note) > SPECIAL_MAX_DIST) {
            return;
        }

        // Apply special note effects
        switch (noteComponent.getType()) {
            case "Bomb":
                // Clear all notes
                clearLane(laneComponent);
                gameManager.displayMessage("Lane Clear");
                break;
            case "DoubleScore":
                gameManager.doubleScore();
                gameManager.displayMessage("Double Score");
                break;
            case "SpeedUp":
                applySpeedUp();
                break;
            case "SlowDown":
                applySlowDown();
                break;
        }
    }

    private void clearLane(LaneComponent laneComponent) {
        for (Entity note : laneComponent.getNotes()) {
            entityManager.removeEntity(note);
        }
        laneComponent.clear();
    }

    private void applySpeedUp() {
        gameManager.displayMessage("Speed Up");
        gameManager.incScore(SPEED_UP_SLOW_DOWN_SCORE);
        System.out.println("Speed offset before speed up: " + gameManager.getSpeedOffset());
        gameManager.setSpeedOffset(gameManager.getSpeedOffset() + 1);
        System.out.println("Speed offset after speed up: " + gameManager.getSpeedOffset());
    }

    private void applySlowDown() {
        gameManager.displayMessage("Slow Down");
        gameManager.incScore(SPEED_UP_SLOW_DOWN_SCORE);
        // Make sure speed doesn't reach 0 or else notes won't move
        System.out.println("Speed offset before slow down: " + gameManager.getSpeedOffset());
        int newSpeedOffset = Math.max(0, gameManager.getSpeedOffset() - 1);
        System.out.println("Speed offset after slow down: " + gameManager.getSpeedOffset());
        gameManager.setSpeedOffset(newSpeedOffset);
    }

    /**
     * Updates the game's score based on the note's distance from the target.
     * Null distance means that there weren't any notes, which counts as a miss.
     *
     * @param dist the distance from the target.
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
     * Returns the distance between the pressed note and the target. Only works on Note, not HoldNote.
     *
     * @return The distance from the pressed note from the target.
     */
    private double calculateNoteDist(LaneComponent laneComponent, Entity note) {
        return Math.abs(laneComponent.getTargetY() - note.getY());
    }


    /**
     * Check for notes going out of bounds, and apply penalty.
     */
    private void checkOutOfBounds(Entity lane) {
        LaneComponent laneComponent = lane.getComponent(LaneComponent.class);
        // Account for potentially more than one note going out of bounds at once, at high note speeds.
        while (true) {
            Entity note = laneComponent.peek();
            if (note == null || note.getY() < gameManager.getWindowHeight()) {
                break;
            }
            // Remove the note from the lane, but let out of bounds system handle removing it from entity manager.
            laneComponent.dequeue();

            // Apply miss to non-special notes
            if (!note.getComponent(NoteComponent.class).isSpecial()) {
                gameManager.updateScore(ScoreLabel.MISS);
            }
        }
    }
}
