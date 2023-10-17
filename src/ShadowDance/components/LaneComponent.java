package ShadowDance.components;

import ShadowDance.entities.Entity;
import ShadowDance.entities.HoldNote;
import ShadowDance.entities.Note;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LaneComponent extends Component {
    private final static int TARGET_Y = 657;
    private final String type;
    private Entity activeHoldNote = null;
    private LinkedHashSet<Entity> notes = new LinkedHashSet<>();

    public LaneComponent(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public int getTargetY() {
        return TARGET_Y;
    }

    public void setHoldNote(Entity note) {
        activeHoldNote = note;
    }

    public void unsetHoldNote() {
        activeHoldNote = null;
    }

    public Entity getActiveHoldNote() {
        return activeHoldNote;
    }

    public void addNote(Entity note) {
        notes.add(note);
    }

    public void removeNote(Entity note) {
        notes.remove(note);
    }

    public Entity peek() {
        Iterator<Entity> iter = notes.iterator();
        if (iter.hasNext()) {
            return iter.next();
        }
        return null;
    }

    public Entity dequeue() {
        Entity note = peek();
        notes.remove(note);
        return note;
    }

    public void clear() {
        notes.clear();
    }

    public LinkedHashSet<Entity> getNotes() {
        return notes;
    }
}
