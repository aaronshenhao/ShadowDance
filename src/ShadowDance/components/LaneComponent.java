package ShadowDance.components;

import ShadowDance.entities.Entity;

import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * This component stores a set of notes for a lane as a queue, and keeps track of any notes being held. It also has
 * convenience methods for accessing and modifying the queue. Due to the flexibility of entities, a note can literally
 * be any entity.
 */
public class LaneComponent extends Component {
    private final static int TARGET_Y = 657;
    private final LinkedHashSet<Entity> notes = new LinkedHashSet<>();
    private final String type;
    private Entity activeHoldNote = null;

    /**
     * Creates a new lane component.
     * @param type an identifier of the lane's type.
     */
    public LaneComponent(String type) {
        this.type = type;
    }

    /**
     * Returns the type identifier of the lane.
     * @return the lane's type.
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the target y-coordinate for where notes should be pressed.
     * @return the y-coordinate of the target.
     */
    public int getTargetY() {
        return TARGET_Y;
    }

    /**
     * Sets the given note as the current note being held. This should be the first note in the queue.
     * @param note the hold note.
     */
    public void setHoldNote(Entity note) {
        activeHoldNote = note;
    }

    /**
     * Unsets the current note being held.
     */
    public void unsetHoldNote() {
        activeHoldNote = null;
    }

    /**
     * Gets the current note being held. This should be the first note in the queue.
     * @return the note being currently held.
     */
    public Entity getActiveHoldNote() {
        return activeHoldNote;
    }

    /**
     * Adds a note to the end of the queue.
     * @param note the note.
     */
    public void addNote(Entity note) {
        notes.add(note);
    }

    /**
     * Removes a note
     * @param note
     */
    public void removeNote(Entity note) {
        notes.remove(note);
    }

    /**
     * Returns the first element of the notes queue, without dequeuing it.
     * @return the first element of the notes queue.
     */
    public Entity peek() {
        Iterator<Entity> iter = notes.iterator();
        if (iter.hasNext()) {
            return iter.next();
        }
        return null;
    }

    /**
     * Dequeues the first element in the notes queue and returns it.
     * @return
     */
    public Entity dequeue() {
        Entity note = peek();
        notes.remove(note);
        return note;
    }

    /**
     * Clears all the notes in the queue.
     */
    public void clear() {
        notes.clear();
    }

    /**
     * Gets the queue.
     * @return a reference to the queue.
     */
    public LinkedHashSet<Entity> getNotes() {
        return notes;
    }
}
