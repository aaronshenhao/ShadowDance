package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

/**
 * This system acts on all entities with a MovementComponent. Entities with this component can move in 2D.
 */
public class MovementSystem extends GameSystem {
    private final TrackedEntitiesSet entities = entityManager.trackEntitiesWith(MovementComponent.class);

    /**
     * Initializes the system.
     * @param gameManager the game manager.
     */
    public MovementSystem(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Updates the position of all entities based on their velocity.
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            PositionComponent posComp = entity.getComponent(PositionComponent.class);
            MovementComponent component = entity.getComponent(MovementComponent.class);
            posComp.add(component.getVelocity());
        }
    }
}
