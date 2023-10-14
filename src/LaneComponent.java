import java.util.LinkedList;

public class LaneComponent extends Component {
    private final static int TARGET_Y = 657;
    private final LinkedList<Note> notes = new LinkedList<>();
    private HoldNote activeHoldNote = null;

    public void addNote(Note note) {
        notes.add(note);
    }
    public LinkedList<Note> getNotes() {
        return notes;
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
    public int getTargetY() {
        return TARGET_Y;
    }
}
