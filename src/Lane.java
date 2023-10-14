import bagel.Image;

import java.util.LinkedList;
import java.util.Queue;

public class Lane extends Entity {
    private final static int TARGET_Y = 657;
    private final String type;
    private final int max_y_bound;

    private final LinkedList<Note> notes = new LinkedList<>();
    private HoldNote activeHoldNote = null;
    private int speedOffset = 1;

    public Lane(String type, Image sprite, double x, double y, int max_y_bound) {
        this.type = type;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
        this.max_y_bound = max_y_bound;
    }

    /**
     * Detects out of bounds notes
     * @return
     */
    public int checkOutOfBounds() {
        int numOutOfBounds = 0;
        while (true) {
            Note lowestNote = notes.peek();
            if (lowestNote == null || lowestNote.getY() < max_y_bound) {
                break;
            }
            notes.poll();
            numOutOfBounds += 1;
        }
        return numOutOfBounds;
    }

    @Override
    public void update() {
        for (Note note : notes) {
            note.update(speedOffset);
            // TODO: Check out of bounds
        }
    }

    @Override
    public void render() {
        super.render();
        for (Note note : notes) {
            note.render();
        }
    }

    public void addNote(Note note) {
        notes.add(note);
    }

    public String getType() {
        return type;
    }

    public Queue<Note> getNotes() {
        return notes;
    }

    public int getTargetY() {
        return TARGET_Y;
    }

    public void holdNote(HoldNote note) {
        activeHoldNote = note;
    }

    public void unholdNote() {
        activeHoldNote = null;
    }

    public HoldNote getActiveHoldNote() {
        return activeHoldNote;
    }

    /**
     * Clears all notes in a lane, unbinds actively held notes.
     */
    public void clear() {
        notes.clear();
        activeHoldNote = null;
    }

    /**
     * Increases speed of all notes by 1.
     */
    public void incSpeedOffset() {
        speedOffset += 1;
    }

    /**
     * Decreases speed of all notes by 1.
     */
    public void decSpeedOffset() {
        speedOffset -= 1;
        // Minimum speed is 1
        speedOffset = Math.max(1, speedOffset);
    }
}
