package ShadowDance.entities;

import ShadowDance.components.RenderComponent;
import ShadowDance.components.SidewaysMovementComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * An enemy contains a component to move from side to side.
 */
public class Enemy extends Entity {
    public Enemy(Vector2D position, int speed, int xMin, int xMax, Image sprite) {
        this.position = position;
        addComponents(new RenderComponent(sprite),
                      new SidewaysMovementComponent(xMin, xMax, speed));
    }
}
