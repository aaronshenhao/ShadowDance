package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.SideWaysMovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

public class SidewaysMovementSystem extends GameSystem {
    private final TrackedEntitiesSet entities;

    public SidewaysMovementSystem(GameManager gameManager) {
        super(gameManager);
        entities = entityManager.trackEntitiesWith(SideWaysMovementComponent.class);
    }


    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            // Flip direction if reach the edge
            SideWaysMovementComponent component = entity.getComponent(SideWaysMovementComponent.class);
            double x = entity.getX();
            if (x <= component.getXMin() || x >= component.getXMax()) {
                component.setSpeed(-component.getSpeed());
            }

            // Update position
            entity.setX(entity.getX() + component.getSpeed());
        }
    }
}
