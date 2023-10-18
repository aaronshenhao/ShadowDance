package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

import java.util.LinkedList;
import java.util.List;

/**
 * This system removes entities once they are well clear of the screen. This allows notes to not suddenly disappear as
 * half of them are still on the screen, as removal is handled by this system. It currently works on entities with a
 * MovementComponent and NoteMovementComponent.
 */
public class OutOfBoundsSystem extends GameSystem {
    final TrackedEntitiesSet projectiles = entityManager.trackEntitiesWith(MovementComponent.class);
    final TrackedEntitiesSet notes = entityManager.trackEntitiesWith(NoteMovementComponent.class);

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
        // Store entities to remove first to avoid concurrent modification exception.
        LinkedList<Entity> entitiesToRemove = new LinkedList<>();
        for (Entity projectile : projectiles) {
            checkBounds(projectile, entitiesToRemove);
        }
        for (Entity note : notes) {
            checkBounds(note, entitiesToRemove);
        }

        // Remove the entities
        entityManager.removeEntities(entitiesToRemove);
    }

    /**
     * Given an entity and a results list, adds entity to the list if its out of bounds.
     * @param entity
     */
    private void checkBounds(Entity entity, List<Entity> results) {
        double x = entity.getComponent(PositionComponent.class).getX();
        double y = entity.getComponent(PositionComponent.class).getY();
        double maxWidth = gameManager.getWindowWidth();
        double maxHeight = gameManager.getWindowHeight();

        // Assumes that largest object has a width and height equal to the window. Remove it once it gets out of range.
        if (x < -maxWidth || x > 2*maxWidth || y < -maxHeight || y > 2*maxHeight) {
            results.add(entity);
        }
    }
}
