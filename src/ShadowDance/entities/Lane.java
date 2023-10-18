package ShadowDance.entities;

import ShadowDance.components.LaneComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A Lane contains a lane component, which acts as a container of notes.
 */
public class Lane extends Entity {

    /**
     * Creates a new lane.
     *
     * @param type     an identifier for the type of lane. Should be capitalized.
     * @param position a position vector, in pixels.
     * @param sprite   a bagel.Image object.
     */
    public Lane(String type, Vector2D position, Image sprite) {
        addComponents(new PositionComponent(position),
                      new RenderComponent(sprite),
                      new LaneComponent(type));
    }
}
