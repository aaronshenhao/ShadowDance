import bagel.Image;

import java.util.LinkedList;

import static java.lang.Math.abs;

public class Lane extends Entity {
    private final static int NOTE_CENTER_Y_POS = 657;
    private final String type;
    private final int max_y_bound;

    private final LinkedList<Note> notes = new LinkedList<>();

    public Lane(String type, Image sprite, double x, double y, int max_y_bound) {
        this.type = type;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
        this.max_y_bound = max_y_bound;
    }

    /**
     * Returns the distance between the latest note and the lane. Will return null if no note in lane.
     * @return The distance from the latest note to the target. Returns -1 if no notes.
     */
    public double pressNote() {
        Note note = notes.poll();
        if (note == null) {
            return -1;
        } else {
            return abs(NOTE_CENTER_Y_POS - note.getY());
        }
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
}
