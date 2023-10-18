package ShadowDance.entities;

import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A guardian. Doesn't move.
 */
public class Guardian extends Entity {
    /**
     * Creates a new guardian.
     * @param position the position vector, in pixels.
     * @param sprite a bagel.Image object representing the sprite.
     */
    public Guardian(Vector2D position, Image sprite) {
        this.addComponents(new PositionComponent(position),
                           new RenderComponent(sprite));
    }
}
