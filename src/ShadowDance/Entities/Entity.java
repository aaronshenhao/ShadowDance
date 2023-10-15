package ShadowDance.Entities;

import bagel.Image;
import bagel.Input;

/**
 * A generic class for entities. An entity has a sprite and a position. Basic getters, setters and rendering code
 * implemented.
 *
 * Entities should ideally not know about each other, and interactions should be handled using systems.
 */
public abstract class Entity {
    protected double x;
    protected double y;
    protected Image sprite;

    public void update() {
    }

    public void render() {
        sprite.draw(x, y);
    }

    public void handleInput(Input input) {
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
