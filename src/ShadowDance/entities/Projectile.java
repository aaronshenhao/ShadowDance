package ShadowDance.entities;

import ShadowDance.components.MovementComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.DrawOptions;
import bagel.Image;

/**
 * A projectile, which can move in 2D space.
 */
public class Projectile extends Entity {
    /**
     * Creates a new Projectile.
     * @param position the position vector, in pixels.
     * @param velocity the velocity, in pixels per second.
     * @param sprite a bagel.Image object.
     */
    public Projectile(Vector2D position, Vector2D velocity, Image sprite) {
        // Rotate projectile to match direction
        DrawOptions drawOptions = new DrawOptions().setRotation(velocity.getAngle());

        addComponents(new PositionComponent(position),
                      new RenderComponent(sprite, drawOptions),
                      new MovementComponent(velocity));
    }
}
