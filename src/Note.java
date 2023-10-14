import bagel.Image;
import bagel.Input;

public class Note extends Entity implements Comparable<Note> {
    private final int DEFAULT_SPEED = 2;
    private int speed = DEFAULT_SPEED;
    private final String type;
    private final boolean special;
    private final String laneType; // Decouple from Lane class, don't store direct reference to Lane.
    private final int frame;

    public Note(String type, boolean special, String laneType, Image sprite, int frame, int x, int y) {
        this.type = type;
        this.special = special;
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

    public void update(int speedOffset) {
        this.y += speed + speedOffset;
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

    public String getType() {
        return type;
    }

    public boolean isSpecial() {
        return special;
    }
}
