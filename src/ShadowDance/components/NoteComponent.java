package ShadowDance.components;

import ShadowDance.entities.Entity;
import ShadowDance.entities.Lane;

/**
 * A note component, containing all the necessary data for normal and hold notes. Keeps track of a note's type,
 * whether it's special, the frame it spawns in, as well as its designated lane.
 */
public class NoteComponent extends Component {
    private final static int HOLD_NOTE_HALF_HEIGHT = 82;

    private final String type;
    private final boolean special;
    private final Entity lane;
    private final int frame;

    /**
     * Creates a note component.
     * @param type an identifier for the note's type.
     * @param special designates whether a note is special.
     * @param lane the associated lane of a note.
     * @param frame the frame the note spawns in.
     */
    public NoteComponent(String type, boolean special, Entity lane, int frame) {
        this.type = type;
        this.special = special;
        this.lane = lane;
        this.frame = frame;
    }

    /**
     * Get the frame the note spawns in.
     * @return the frame the ntoe spawns in.
     */
    public int getFrame() {
        return frame;
    }

    /**
     * Get the type identifier of the note.
     * @return the note's type.
     */
    public String getType() {
        return type;
    }

    /**
     * Returns a boolean value indicating whether the note is special.
     * @return true if the note is special, else false.
     */
    public boolean isSpecial() {
        return special;
    }

    /***
     * Gets the lane the note appears in. A note only ever appears in one lane.
     * @return the lane the note is assigned to.
     */
    public Entity getLane() {
        return lane;
    }
}
