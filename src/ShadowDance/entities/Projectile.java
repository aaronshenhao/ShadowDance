package ShadowDance.entities;

import ShadowDance.components.MovementComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.DrawOptions;
import bagel.Image;

public class Projectile extends Entity {
    private final DrawOptions drawOptions;


    public Projectile(Vector2D position, Vector2D velocity, Image sprite) {
        this.position = position;
        this.sprite = sprite;

        // Rotate projectile to match direction
        drawOptions = new DrawOptions();
        drawOptions.setRotation(velocity.getAngle());

        addComponents(new RenderComponent(position, sprite),
                      new MovementComponent(velocity));
    }

    @Override
    public void render() {
        sprite.draw(position.getX(), position.getY(), drawOptions);
    }
}
