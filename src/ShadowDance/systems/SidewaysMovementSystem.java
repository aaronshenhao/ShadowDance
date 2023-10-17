package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.SidewaysMovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

/**
 * This system makes entities with SidewaysMovementComponent move back and forth horizontally at a set speed,
 * between the bounds given in the component.
 */
public class SidewaysMovementSystem extends GameSystem {
    private final TrackedEntitiesSet entities;

    /**
     * Constructs the system and starts tracking the entities with SidewaysMovementComponent.
     * @param gameManager the game manager.
     */
    public SidewaysMovementSystem(GameManager gameManager) {
        super(gameManager);
        entities = entityManager.trackEntitiesWith(SidewaysMovementComponent.class);
    }


    /**
     * The position of each target entity is updated. Entities will flip when they reach their set boundaries.
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            // Flip direction if reach the edge
            SidewaysMovementComponent component = entity.getComponent(SidewaysMovementComponent.class);
            double x = entity.getX();
            if (x <= component.getXMin() || x >= component.getXMax()) {
                component.setSpeed(-component.getSpeed());
            }

            // Update position
            entity.setX(entity.getX() + component.getSpeed());
        }
    }
}
