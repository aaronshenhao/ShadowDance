package ShadowDance.entities;

import ShadowDance.components.NoteComponent;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.util.Vector2D;
import bagel.Image;

/**
 * A note, which contains components for interacting with lane, as well as a component for moving downwards.
 */
public class Note extends Entity {

    /**
     * Creates a new note.
     * @param type an identifier for the type of note. Should be capitalized.
     * @param special a boolean value representing whether a note is non-standard.
     * @param lane a reference to the note's lane.
     * @param frame the frame it spawns in.
     * @param position the position vector, in pixels.
     * @param speed the speed at which it falls, in pixels per frame.
     * @param sprite a bagel.Image object representing the sprite.
     */
    public Note(String type, boolean special, Entity lane, int frame, Vector2D position, int speed, Image sprite) {

        addComponents(new PositionComponent(position),
                      new RenderComponent(sprite),
                      new NoteComponent(type, special, lane, frame),
                      new NoteMovementComponent(speed));
    }
}
