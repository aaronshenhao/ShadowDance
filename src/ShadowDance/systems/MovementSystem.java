package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

public class MovementSystem extends GameSystem {
    private final TrackedEntitiesSet entities;

    public MovementSystem(GameManager gameManager) {
        super(gameManager);
        entities = entityManager.trackEntitiesWith(MovementComponent.class);
    }

    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            MovementComponent component = entity.getComponent(MovementComponent.class);
            entity.addToPos(component.getVelocity());
        }
    }
}
