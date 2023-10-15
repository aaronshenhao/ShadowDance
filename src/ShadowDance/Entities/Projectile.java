package ShadowDance.Entities;

import bagel.DrawOptions;
import bagel.Image;

public class Projectile extends Entity {
    private double xVelocity;
    private double yVelocity;
    private final DrawOptions drawOptions;


    public Projectile(double x, double y, double xVelocity, double yVelocity, Image sprite) {
        this.x = x;
        this.y = y;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.sprite = sprite;
        drawOptions = new DrawOptions();
        drawOptions.setRotation(Math.atan2(yVelocity, xVelocity));
    }

    @Override
    public void render() {
        sprite.draw(x, y, drawOptions);
    }

    @Override
    public void update() {
        x += xVelocity;
        y += yVelocity;
    }
}
