package ShadowDance.entities;

import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.components.SidewaysMovementComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * An enemy contains a component to move from side to side.
 */
public class Enemy extends Entity {
    /**
     * Creates a new enemy.
     * @param position the position vector, in pixels.
     * @param speed the speed, in pixels per frame.
     * @param xMin the minimum x-coordinate before it turns back, in pixels.
     * @param xMax the maximum x-coordinate before it turns back, in pixels.
     * @param sprite a bagel.Image object.
     */
    public Enemy(Vector2D position, int speed, int xMin, int xMax, Image sprite) {
        addComponents(new PositionComponent(position),
                      new RenderComponent(sprite),
                      new SidewaysMovementComponent(xMin, xMax, speed));
    }
}
