package ShadowDance.entities;

import ShadowDance.util.Vector2D;
import bagel.DrawOptions;
import bagel.Image;

public class Projectile extends Entity {
    private final Vector2D velocity;
    private final DrawOptions drawOptions;


    public Projectile(Vector2D position, Vector2D velocity, Image sprite) {
        this.position = position;
        this.velocity = velocity;
        this.sprite = sprite;

        // Rotate projectile to match direction
        drawOptions = new DrawOptions();
        drawOptions.setRotation(velocity.getAngle());
    }

    @Override
    public void render() {
        sprite.draw(position.getX(), position.getY(), drawOptions);
    }

    @Override
    public void update() {
        position.add(velocity);
    }
}
