package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.components.PositionComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

/**
 * This system moves notes down vertically, as well as applying any speed modifiers.
 */
public class NoteMovementSystem extends GameSystem {
    private static final int DEFAULT_NOTE_SPEED = 2;

    private final TrackedEntitiesSet entities;

    /**
     * Initializes the system.
     * @param gameManager the game manager.
     */
    public NoteMovementSystem(GameManager gameManager) {
        super(gameManager);
        entities = entityManager.trackEntitiesWith(NoteMovementComponent.class);
    }

    /**
     * Updates the position of all notes, and applies any speed modifiers.
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            // Apply any speed offsets as well
            entity.getComponent(PositionComponent.class).add(0, DEFAULT_NOTE_SPEED + gameManager.getSpeedOffset());
        }
    }
}