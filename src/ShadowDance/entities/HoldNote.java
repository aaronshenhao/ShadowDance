package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A hold note.
 */
public class HoldNote extends Note {

    public HoldNote(String type, boolean special, Lane lane, Image sprite,
                    int frame, Vector2D position, int speed) {

        super(type, special, lane, sprite, frame, position, speed);
    }


}
