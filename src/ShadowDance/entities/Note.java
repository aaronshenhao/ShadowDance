package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

public class Note extends Entity implements Comparable<Note> {
    private int speed;
    private final String type;
    private final boolean special;
    private final String laneType; // Decouple from ShadowDance.ShadowDance.Entities.Lane class, don't store direct reference to ShadowDance.ShadowDance.Entities.Lane.
    private final int frame;

    public Note(String type, boolean special, String laneType, Image sprite, int frame,
                Vector2D position, int speed) {
        this.type = type;
        this.special = special;
        this.laneType = laneType;
        this.frame = frame;
        this.sprite = sprite;
        this.position = position;
        this.speed = speed;
    }

    @Override
    public void update() {
        setY(getY() + speed);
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
}
