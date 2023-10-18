package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.components.LaneComponent;
import ShadowDance.components.NoteComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.config.*;
import ShadowDance.entities.*;
import ShadowDance.util.Vector2D;
import bagel.Image;
import bagel.Input;

import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

/**
 * This system loads files from the given world file, instantiates all notes and lanes, then progressively loads
 * notes into their respective lanes when it reaches specified frame.
 * <p>
 * Assumes the world file is properly formatted. This means that Lane rows should come first, followed by Note rows.
 * Notes should already be sorted by frames in ascending order.
 */
public class LoaderSystem extends GameSystem {
    private final static int LANE_CENTER_Y_POS = 384;
    private final static int NOTE_START_Y_POS = 100;
    private final static int DEFAULT_NOTE_SPEED = 2;

    private final LinkedList<Note> queuedNotes = new LinkedList<>();
    private final HashMap<String, Lane> lanes = new HashMap<>();

    public LoaderSystem(GameManager gameManager) {
        super(gameManager);
        loadLevel(gameManager.getWorldFilePath());
    }

    @Override
    public void update(Input input) {
        addQueuedNotes();
    }

    /**
     * Adds (activate) queued notes into their associated lane when it reaches their turn.
     */
    private void addQueuedNotes() {
        long currentFrame = gameManager.getFrame();
        Note note = queuedNotes.peek();

        // Return if no queued notes.
        if (note == null) {
            gameManager.setHasQueuedNotes(false);
            return;
        }

        // Return if queued note is not due yet
        NoteComponent noteComponent = note.getComponent(NoteComponent.class);
        if (noteComponent.getFrame() > currentFrame) {
            return;
        }

        // Remove from queued notes and add note to lane and entity manager
        queuedNotes.poll();
        noteComponent.getLane().getComponent(LaneComponent.class).addNote(note);
        entityManager.addEntity(note);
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

        Lane lane = new Lane(type, new Vector2D(xPos, LANE_CENTER_Y_POS), laneSprite);
        lanes.put(type, lane);
        entityManager.addEntity(lane);
    }

    /**
     * Adds a new note to the note queue.
     */
    private void addNote(String laneType, String noteType, int frame) {
        // Create note and add to queue
        Lane lane = lanes.get(laneType);
        Vector2D position = new Vector2D(lane.getComponent(PositionComponent.class).getX(), NOTE_START_Y_POS);
        Image noteSprite = NoteConfig.getSprite(laneType, noteType);
        boolean isSpecial = NoteConfig.isSpecial(noteType);

        queuedNotes.add(new Note(noteType, isSpecial, lane, frame, position, DEFAULT_NOTE_SPEED, noteSprite
        ));
    }
}
