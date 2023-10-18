package ShadowDance.systems;

import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.*;
import ShadowDance.entities.*;

import ShadowDance.GameManager;
import bagel.Input;

import java.util.LinkedList;

/**
 * This system handles collisions between enemies and notes, as well as projectiles and enemies.
 * Projectiles are currently being identified by their MovementComponent.
 */
public class CollisionSystem extends GameSystem {
    private static final int NOTE_ENEMY_COLLISION_DIST = 104;
    private static final int PROJECTILE_ENEMY_COLLISION_DIST = 62;

    private final TrackedEntitiesSet notes = entityManager.trackEntitiesWith(NoteComponent.class);;
    private final TrackedEntitiesSet enemies = entityManager.trackEntitiesWith(SidewaysMovementComponent.class);
    private final TrackedEntitiesSet projectiles = entityManager.trackEntitiesWith(MovementComponent.class);

    /**
     * Initializes the system.
     * @param gameManager the game manager.
     */
    public CollisionSystem(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Checks for collisions.
     * @param input an input object.
     */
    @Override
    public void update(Input input) {
        handleCollisions();
    }

    /**
     * Handles collisions between notes and enemies, and projectiles and enemies.
     */
    private void handleCollisions() {
        // Maintain list of colliding entities, avoid concurrent modification of lists.
        final LinkedList<Entity> entitiesToRemove = new LinkedList<>();

        // Check for collisions
        for (Entity enemy : enemies) {
            // Enemy note collisions
            for (Entity note : notes) {
                if (isColliding(enemy, note, NOTE_ENEMY_COLLISION_DIST)) {
                    entitiesToRemove.add(note);
                    // Remove note from their lanes
                    NoteComponent noteComponent = note.getComponent(NoteComponent.class);
                    noteComponent.getLane().getComponent(LaneComponent.class).removeNote(note);
                }
            }
            // Projectile enemy collisions
            for (Entity projectile : projectiles) {
                if (isColliding(enemy, projectile, PROJECTILE_ENEMY_COLLISION_DIST)) {
                    entitiesToRemove.add(enemy);
                    entitiesToRemove.add(projectile);
                }
            }
        }

        // Remove colliding entities from game manager
        entityManager.removeEntities(entitiesToRemove);
    }

    private boolean isColliding(Entity a, Entity b, double collisionDist) {
        // Check if distance squared is less than minimum collision dist squared
        PositionComponent posComponentA = a.getComponent(PositionComponent.class);
        PositionComponent posComponentB = b.getComponent(PositionComponent.class);
        return posComponentA.getPos().sqDistTo(posComponentB.getPos()) <= collisionDist * collisionDist;
    }
}
