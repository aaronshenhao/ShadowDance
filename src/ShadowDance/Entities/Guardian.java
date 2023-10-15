package ShadowDance.Entities;

import bagel.Image;

/**
 * A guardian. Doesn't move.
 */
public class Guardian extends Entity {
    public Guardian(int x, int y, Image sprite) {
        this.x = x;
        this.y = y;
        this.sprite = sprite;
    }
}
