package ShadowDance.components;

import ShadowDance.entities.Lane;
import ShadowDance.systems.LoaderSystem;

/**
 * A note component, containing all the necessary data for normal and hold notes. Keeps track of a note's type,
 * whether it's special, the frame it spawns in, as well as its designated lane.
 */
public class NoteComponent extends Component {
    private final static int HOLD_NOTE_HALF_HEIGHT = 82;

    private final String type;
    private final boolean special;
    private final Lane lane;
    private final int frame;

    public NoteComponent(String type, boolean special, Lane lane, int frame) {
        this.type = type;
        this.special = special;
        this.lane = lane;
        this.frame = frame;
    }

    public int getFrame() {
        return frame;
    }

    public String getType() {
        return type;
    }

    public boolean isSpecial() {
        return special;
    }

    public Lane getLane() {
        return lane;
    }
}
