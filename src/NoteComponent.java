public class NoteComponent extends Component implements Comparable<NoteComponent> {
    private final LaneComponent laneComponent;
    private final String type;
    private final boolean special;
    private final String laneType;
    private final int frame;

    NoteComponent(LaneComponent laneComponent, String type, boolean special, String laneType, int frame) {
        this.laneComponent = laneComponent;
        this.type = type;
        this.special = special;
        this.laneType = laneType;
        this.frame = frame;
    }

    @Override
    public int compareTo(NoteComponent noteComponent) {
        return frame - noteComponent.frame;
    }

    public int getFrame() {
        return frame;
    }

    public String getLaneType() {
        return laneType;
    }

    public String getType() {
        return type;
    }

    public boolean isSpecial() {
        return special;
    }
}
