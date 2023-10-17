package ShadowDance.entities;

import ShadowDance.components.NoteComponent;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A note, which contains components for interacting with lane, as well as a component for moving downwards.
 */
public class Note extends Entity {

    public Note(String type, boolean special, Lane lane, Image sprite, int frame,
                Vector2D position, int speed) {
        this.position = position;

        addComponents(new RenderComponent(sprite),
                      new NoteComponent(type, special, lane, frame),
                      new NoteMovementComponent(speed));
    }
}
