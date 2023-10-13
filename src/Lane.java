import bagel.Image;

import java.util.LinkedList;
import java.util.Queue;

public class Lane extends Entity {
    private final static int TARGET_Y = 657;
    private final String type;
    private final int max_y_bound;

    private final LinkedList<Note> notes = new LinkedList<>();
    private HoldNote activeHoldNote = null;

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
            note.update();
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
}
