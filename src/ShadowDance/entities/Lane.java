package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * A Lane entity, which also acts as a container for notes, and keeps track of active hold notes.
 * <p>
 * Ideally, it should know nothing about Note entities. This can be resolved in the future by using a
 * component design pattern.
 */
public class Lane extends ParentEntity<LinkedHashSet<Entity>> {
    private final static int TARGET_Y = 657;
    private final String type;

    private HoldNote activeHoldNote = null;

    public Lane(String type, Image sprite, Vector2D position) {
        super(new LinkedHashSet<>());
        this.type = type;
        this.sprite = sprite;
        this.position = position;
    }

    public String getType() {
        return type;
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
        clearChildren();
        activeHoldNote = null;
    }

    public Entity peek() {
        Iterator<Entity> iter = children.iterator();
        if (iter.hasNext()) {
            return iter.next();
        }
        return null;
    }

    public Entity dequeue() {
        Entity note = peek();
        removeChild(note);
        return note;
    }
}
