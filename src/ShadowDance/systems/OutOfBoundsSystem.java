package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

import javax.sound.midi.Track;

public class OutOfBoundsSystem extends GameSystem {
    TrackedEntitiesSet projectiles = entityManager.trackEntitiesWith(MovementComponent.class);
    TrackedEntitiesSet notes = entityManager.trackEntitiesWith(NoteMovementComponent.class);

    public OutOfBoundsSystem(GameManager gameManager) {
        super(gameManager);
    }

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
        if (x < maxWidth || x > maxWidth || y < maxHeight || y > maxHeight) {
            entityManager.removeEntity(entity);
        }
    }
}
