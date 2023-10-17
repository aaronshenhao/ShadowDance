package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

import javax.sound.midi.Track;

/**
 * This system removes entities once they are well clear of the screen. This allows notes to not suddenly disappear as
 * half of them are still on the screen, as removal is handled by this system. It currently works on entities with a
 * MovementComponent and NoteMovementComponent.
 */
public class OutOfBoundsSystem extends GameSystem {
    TrackedEntitiesSet projectiles = entityManager.trackEntitiesWith(MovementComponent.class);
    TrackedEntitiesSet notes = entityManager.trackEntitiesWith(NoteMovementComponent.class);

    /**
     * Initializes the system.
     *
     * @param gameManager the game manager.
     */
    public OutOfBoundsSystem(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Checks all target entities to see if they are within bounds. An entity will be removed it has exceeded a window's
     * width to the left or right, and a window's height above or below.
     *
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        for (Entity projectile : projectiles) {
            checkBounds(projectile);
        }
        for (Entity note : notes) {
            checkBounds(note);
        }
    }

    private void checkBounds(Entity entity) {
        double x = entity.getX();
        double y = entity.getY();
        double maxWidth = gameManager.getWindowWidth();
        double maxHeight = gameManager.getWindowHeight();

        // Assumes that largest object has a width and height equal to the window. Remove it once it gets out of range.
        if (x < -maxWidth || x > gameManager.getWindowWidth() + maxWidth ||
                y < -maxHeight || y > gameManager.getWindowHeight() + maxHeight) {
            entityManager.removeEntity(entity);
        }
    }
}
