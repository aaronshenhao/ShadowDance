package ShadowDance.entities;

import ShadowDance.components.LaneComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A Lane contains a lane component, which acts as a container of notes.
 */
public class Lane extends Entity {

    public Lane(String type, Image sprite, Vector2D position) {
//        super(new LinkedHashSet<>());
        this.position = position;
        addComponents(new RenderComponent(sprite),
                      new LaneComponent(type));
    }
}
