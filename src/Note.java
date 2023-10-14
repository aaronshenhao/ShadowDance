import bagel.Image;

public class Note extends Entity implements Comparable<Note> {
    private int speed;
    private final String type;
    private final boolean special;
    private final String laneType; // Decouple from Lane class, don't store direct reference to Lane.
    private final int frame;

    private final NoteComponent noteComponent;

    public Note(NoteComponent noteComponent, String type, boolean special, String laneType, Image sprite, int frame,
                int x, int y, int speed) {
        this.noteComponent = noteComponent;
        this.type = type;
        this.special = special;
        this.laneType = laneType;
        this.frame = frame;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
        this.speed = speed;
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

    public String getType() {
        return type;
    }

    public boolean isSpecial() {
        return special;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }
    public NoteComponent getNoteComponent() {
        return noteComponent;
    }
}
