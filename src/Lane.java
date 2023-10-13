import bagel.Image;

import java.util.LinkedList;

import static java.lang.Math.abs;

public class Lane extends Entity {
    private final static int NOTE_CENTER_Y_POS = 657;
    private final String type;

    private final LinkedList<Note> notes = new LinkedList<>();

    public Lane(String type, Image sprite, double x, double y) {
        this.type = type;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the distance between the latest note and the lane. Will return null if no note in lane.
     */
    public Double pressNote() {
        Note note = notes.poll();
        if (note == null) {
            return null;
        } else {
            return abs(NOTE_CENTER_Y_POS - note.getY());
        }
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
