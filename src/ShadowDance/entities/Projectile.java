package ShadowDance.entities;

import ShadowDance.components.MovementComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.DrawOptions;
import bagel.Image;

/**
 * A projectile, which can move in 2D space.
 */
public class Projectile extends Entity {
    public Projectile(Vector2D position, Vector2D velocity, Image sprite) {
        this.position = position;

        // Rotate projectile to match direction
        DrawOptions drawOptions = new DrawOptions().setRotation(velocity.getAngle());

        addComponents(new RenderComponent(sprite, drawOptions),
                      new MovementComponent(velocity));
    }
}
