package ShadowDance.Entities;

import bagel.Image;

/**
 * A hold note.
 */
public class HoldNote extends Note {
    private final static int HALF_HEIGHT = 82;

    public HoldNote(String type, boolean special, String laneType, Image sprite,
                    int frame, int x, int y, int speed) {

        super(type, special, laneType, sprite, frame, x, y, speed);
    }

    /**
     * @return the y coordinate  of the bottom of the note.
     */
    public double getYStart() {
        return y + HALF_HEIGHT;
    }
    /**
     * @return the y position of the top of the note.
     */
    public double getYEnd() {
        return y - HALF_HEIGHT;
    }
}
