package ShadowDance.Entities;

import bagel.Image;

/**
 * Represents an entity. The entity will move between xMin and xMax at the defined speed.
 */
public class Enemy extends Entity {
    private int speed;
    private final int xMin;
    private final int xMax;

    public Enemy(int x, int y, int speed, int xMin, int xMax, Image sprite) {
        this.x = x;
        this.y = y;
        this.xMin = xMin;
        this.xMax = xMax;
        this.speed = speed;
        this.sprite = sprite;
    }

    @Override
    public void update() {
        // Flip direction if reach the edge
        if (x == xMin || x == xMax) {
            speed = -speed;
        }

        // Update position
        x += speed;
    }
}
