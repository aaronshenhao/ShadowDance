import bagel.Image;
import bagel.Input;

public class Note extends Entity implements Comparable<Note> {
    private final int DEFAULT_SPEED = 2;
    private int speed = DEFAULT_SPEED;
    private final String type;
    private final String laneType; // Decouple from Lane class
    private final int frame;

    public Note(String type, String laneType, Image sprite, int frame, int x, int y) {
        this.type = type;
        this.laneType = laneType;
        this.frame = frame;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    @Override
    public void update() {
        this.y += speed;
    }

    @Override
    public int compareTo(Note note) {
        return frame - note.frame;
    }

    public int getFrame() {
        return frame;
    }

    public String getLaneType() {
        return laneType;
    }

    public Object getType() {
        return type;
    }
}
