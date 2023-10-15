package ShadowDance.Entities;

import bagel.Image;
import bagel.Input;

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
