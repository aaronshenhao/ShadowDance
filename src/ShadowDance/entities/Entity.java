package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A generic class for entities. An entity has a sprite and a position. Basic getters, setters and rendering code
 * implemented.
 * <p>
 * Entities should ideally not know about each other, and interactions should be handled using systems.
 */
public abstract class Entity {
    protected Entity parent;
    protected Vector2D position = new Vector2D();
    protected Image sprite;

    public void update() {
    }

    public void render() {
        sprite.draw(position.getX(), position.getY());
    }

    public Vector2D getPos() {
        // Returns a new copy of the position, not a direct reference. Prevents bugs.
        return position.copy();
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public void setX(double x) {
        position.setX(x);
    }

    public void setY(double y) {
        position.setY(y);
    }
}
