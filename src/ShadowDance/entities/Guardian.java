package ShadowDance.entities;

import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A guardian. Doesn't move or do anything really.
 */
public class Guardian extends Entity {
    public Guardian(Vector2D position, Image sprite) {
        this.addComponents(new RenderComponent(sprite));

        this.position = position;
    }
}
