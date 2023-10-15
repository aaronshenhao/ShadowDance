package ShadowDance.Entities;

import bagel.Image;

import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * A Lane entity, which also acts as a container for notes, and keeps track of active hold notes.
 *
 * Ideally, it should know nothing about Note entities. This can be resolved in the future by using a
 * component design pattern.
 */
public class Lane extends Entity {
    private final static int TARGET_Y = 657;
    private final String type;

    private final LinkedHashSet<Note> notes = new LinkedHashSet<>();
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

    public void removeNote(Note note) {
        notes.remove(note);
    }

    public String getType() {
        return type;
    }

    public LinkedHashSet<Note> getNotes() {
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

    public Note peek() {
        Iterator<Note> iter = notes.iterator();
        if (iter.hasNext()) {
            return iter.next();
        }
        return null;
    }

    public Note pop() {
        Note note = peek();
        notes.remove(peek());
        return note;
    }
}
