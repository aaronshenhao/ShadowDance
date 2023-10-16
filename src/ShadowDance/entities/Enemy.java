package ShadowDance.entities;

import ShadowDance.components.RenderComponent;
import ShadowDance.components.SideWaysMovementComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * Represents an entity. The entity will move between xMin and xMax at the defined speed.
 */
public class Enemy extends Entity {
    public Enemy(Vector2D position, int speed, int xMin, int xMax, Image sprite) {
        this.position = position;
        this.sprite = sprite;
        addComponents(new RenderComponent(position, sprite),
                      new SideWaysMovementComponent(xMin, xMax, speed));
    }
}
