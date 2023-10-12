import bagel.Image;

import java.io.FileReader;
import java.util.*;

public class LaneManager {
    private final static Image LANE_LEFT_SPRITE = new Image("res/laneLeft.png");
    private final static Image LANE_RIGHT_SRITE = new Image("res/laneRight.png");
    private final static Image LANE_UP_SPRITE = new Image("res/laneUp.png");
    private final static Image LANE_DOWN_SPRITE = new Image("res/laneDown.png");
    private final static Image LANE_SPECIAL_SPRITE = new Image("res/laneSpecial.png");

    private final static Image NOTE_LEFT_SPRITE = new Image("res/noteLeft.png");
    private final static Image NOTE_RIGHT_SPRITE = new Image("res/noteRight.png");
    private final static Image NOTE_UP_SPRITE = new Image("res/noteUp.png");
    private final static Image NOTE_DOWN_SPRITE = new Image("res/noteDown.png");
    private final static Image NOTE_2X_SPRITE = new Image("res/note2x.png");
    private final static Image NOTE_BOMB_SPRITE = new Image("res/noteBomb.png");
    private final static Image NOTE_SPEED_UP_SPRITE = new Image("res/noteSpeedUp.png");
    private final static Image NOTE_SLOW_DOWN_SPRITE = new Image("res/noteSlowDown.png");

    private final static int LANE_CENTER_Y_POS = 384;
    private final static int NOTE_START_Y_POS = 100;

    private final HashMap<String, Lane> lanes = new HashMap<>();
    private final PriorityQueue<Note> queuedNotes = new PriorityQueue<>();

    private final ShadowDance gameManager;

    public LaneManager(ShadowDance shadowDance) {
        gameManager = shadowDance;
    }

    public void update() {
        addQueuedNotes();
        for (Lane lane : lanes.values()) {
            lane.update();
        }
    }

    /**
     * Adds queued notes to their associated lane when it reaches their turn
     */
    private void addQueuedNotes() {
        int currentFrame = gameManager.getFrame();
        while (true) {
            Note note = queuedNotes.peek();
            // Break if no queued notes or if queued note is not due yet
            if (note == null || note.getFrame() > currentFrame) {
                break;
            }
            // Transfer note to their lane and remove from queue.
            lanes.get(note.getLaneType()).addNote(queuedNotes.poll());
        }
    }

    /**
     * Method used to read file and create objects (you can change
     * this method as you wish).
     */
    public void loadLevel(String filepath) {
        try (Scanner scanner = new Scanner(new FileReader(filepath))) {
            while (scanner.hasNextLine()) {
                String[] row = scanner.nextLine().split(",");
                if (row[0].equals("Lane")) {
                    addLane(row[1], Integer.parseInt(row[2]));
                } else {
                    addNote(row[0], row[1], Integer.parseInt(row[2]));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addLane(String type, int xPos) {
        final Lane newLane;

        switch (type) {
            case "Left":
                newLane = new Lane(type, LANE_LEFT_SPRITE, xPos, LANE_CENTER_Y_POS);
                break;
            case "Right":
                newLane = new Lane(type, LANE_RIGHT_SRITE, xPos, LANE_CENTER_Y_POS);
                break;
            case "Up":
                newLane = new Lane(type, LANE_UP_SPRITE, xPos, LANE_CENTER_Y_POS);
                break;
            case "Down":
                newLane = new Lane(type, LANE_DOWN_SPRITE, xPos, LANE_CENTER_Y_POS);
                break;
            case "Special":
                newLane = new Lane(type, LANE_SPECIAL_SPRITE, xPos, LANE_CENTER_Y_POS);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + type);
        }

        lanes.put(type, newLane);
    }

    private void addNote(String laneType, String noteType, int frame) {
        final Image noteSprite;

        switch (laneType) {
            case "Left":
                noteSprite = NOTE_LEFT_SPRITE;
                break;
            case "Right":
                noteSprite = NOTE_RIGHT_SPRITE;
                break;
            case "Up":
                noteSprite = NOTE_UP_SPRITE;
                break;
            case "Down":
                noteSprite = NOTE_DOWN_SPRITE;
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + noteType);
        }

        queuedNotes.add(new Note(noteType, laneType, noteSprite, frame, (int) lanes.get(laneType).getX(),
                NOTE_START_Y_POS));
    }

    private void reset() {
        lanes.clear();
    }

    public void render() {
        for (Lane lane : lanes.values()) {
            lane.render();
        }
    }
}
