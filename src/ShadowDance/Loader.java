package ShadowDance;

import ShadowDance.config.*;
import ShadowDance.entities.*;
import ShadowDance.util.Vector2D;
import bagel.Image;

import java.io.FileReader;
import java.util.HashMap;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Loader {
    private final static int LANE_CENTER_Y_POS = 384;
    private final static int NOTE_START_Y_POS = 100;

    private final PriorityQueue<Note> queuedNotes;
    private final HashMap<String, Lane> lanes;

    public Loader(GameManager gameManager) {
        queuedNotes = gameManager.getQueuedNotes();
        lanes = gameManager.getLanes();
    }

    /**
     * Method used to read file and create objects (you can change
     * this method as you wish).
     */
    public void loadLevel(String worldFilePath) {
        try (Scanner scanner = new Scanner(new FileReader(worldFilePath))) {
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

    /**
     * Adds a new lane to the lane list.
     */
    private void addLane(String type, int xPos) {
        final Image laneSprite = LaneConfig.getSprite(type);

        lanes.put(type, new Lane(type, laneSprite, new Vector2D(xPos, LANE_CENTER_Y_POS)));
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
        Vector2D position = new Vector2D(lane.getX(), NOTE_START_Y_POS);

        // Initialize normal, hold or special notes and add to queue
        switch (noteType) {
            case "Normal":
                queuedNotes.add(new Note(noteType, false, laneType, noteSprite, frame, position,
                        GameManager.DEFAULT_NOTE_SPEED));
                break;
            case "Hold":
                queuedNotes.add(new HoldNote(noteType, false, laneType, noteSprite, frame, position,
                        GameManager.DEFAULT_NOTE_SPEED));
                break;
            case "Bomb":
            case "DoubleScore":
            case "SpeedUp":
            case "SlowDown":
                queuedNotes.add(new Note(noteType, true, laneType, noteSprite, frame, position,
                        GameManager.DEFAULT_NOTE_SPEED));
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + noteType);
        }
    }
}
