package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * Represents an entity. The entity will move between xMin and xMax at the defined speed.
 */
public class Enemy extends Entity {
    private int speed;
    private final int xMin;
    private final int xMax;

    public Enemy(Vector2D position, int speed, int xMin, int xMax, Image sprite) {
        this.position = position;
        this.xMin = xMin;
        this.xMax = xMax;
        this.speed = speed;
        this.sprite = sprite;
    }

    @Override
    public void update() {
        // Flip direction if reach the edge
        double x = getX();
        if (x == xMin || x == xMax) {
            speed = -speed;
        }

        // Update position
        this.setX(x + speed);
    }
}
