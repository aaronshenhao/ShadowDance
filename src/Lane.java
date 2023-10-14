import bagel.Image;

import java.util.LinkedList;
import java.util.Queue;

public class Lane extends Entity {
    private final static int TARGET_Y = 657;
    private final String type;

    private final LinkedList<Note> notes = new LinkedList<>();
    private HoldNote activeHoldNote = null;

    public Lane(String type, Image sprite, double x, double y) {
        this.type = type;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    @Override
    public void render() {
        super.render();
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

    public void pop() {
        notes.poll();
    }
}
