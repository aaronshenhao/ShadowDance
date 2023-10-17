package ShadowDance.systems;

import ShadowDance.GameManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.NoteMovementComponent;
import ShadowDance.entities.Entity;
import bagel.Input;

/**
 * This system moves notes down vertically, as well as applying any speed modifiers.
 */
public class NoteMovementSystem extends GameSystem {
    private static final int DEFAULT_NOTE_SPEED = 2;

    private final TrackedEntitiesSet entities;

    public NoteMovementSystem(GameManager gameManager) {
        super(gameManager);
        entities = entityManager.trackEntitiesWith(NoteMovementComponent.class);
    }

    @Override
    public void update(Input input) {
        for (Entity entity : entities) {
            NoteMovementComponent component = entity.getComponent(NoteMovementComponent.class);
            // Apply any speed offsets as well
            entity.addToPos(0, DEFAULT_NOTE_SPEED + gameManager.getSpeedOffset());
        }
    }
}