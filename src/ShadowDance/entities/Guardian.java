package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A guardian. Doesn't move.
 */
public class Guardian extends Entity {
    public Guardian(Vector2D position, Image sprite) {
        this.position = position;
        this.sprite = sprite;
    }
}
