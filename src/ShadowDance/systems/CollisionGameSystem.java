package ShadowDance.systems;

import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.MovementComponent;
import ShadowDance.components.SideWaysMovementComponent;
import ShadowDance.entities.*;

import ShadowDance.GameManager;
import bagel.Input;

import java.util.HashMap;
import java.util.LinkedHashSet;

/**
 * This system handles collisions between enemies and notes, as well as projectiles and enemies.
 * Projectiles are currently being identified by their MovementComponent.
 */
public class CollisionGameSystem extends GameSystem {
    private static final int NOTE_ENEMY_COLLISION_DIST = 104;
    private static final int PROJECTILE_ENEMY_COLLISION_DIST = 62;

    private final HashMap<String, Lane> lanes;
    private final TrackedEntitiesSet enemies;
    private final TrackedEntitiesSet projectiles;

    public CollisionGameSystem(GameManager gameManager) {
        super(gameManager);
        lanes = gameManager.getLanes();
        enemies = entityManager.trackEntitiesWith(SideWaysMovementComponent.class);
        projectiles = entityManager.trackEntitiesWith(MovementComponent.class);
    }

    @Override
    public void update(Input input) {
        handleCollisions();
    }

    /**
     * Handles collisions between notes and enemies, and projectiles and enemies.
     */
    private void handleCollisions() {
        // Maintain list of colliding entities
        final LinkedHashSet<Note> notesToRemove = new LinkedHashSet<>();
        final LinkedHashSet<Entity> enemiesToRemove = new LinkedHashSet<>();
        final LinkedHashSet<Entity> projectilesToRemove = new LinkedHashSet<>();

        // Check for collisions
        for (Entity enemy : enemies) {
            for (Lane lane : lanes.values()) {
                for (Entity note : lane.getChildren()) {
                    if (isColliding(enemy, note, NOTE_ENEMY_COLLISION_DIST)) {
                        notesToRemove.add((Note) note);
                    }
                }
            }
            for (Entity projectile : projectiles) {
                if (isColliding(enemy, projectile, PROJECTILE_ENEMY_COLLISION_DIST)) {
                    enemiesToRemove.add(enemy);
                    projectilesToRemove.add(projectile);
                }
            }
        }

        // Remove note reference from lane
        for (Note note : notesToRemove) {
            lanes.get(note.getLaneType()).removeChild(note);
        }

        // Remove colliding entities from game manager
        entityManager.removeEntities(enemiesToRemove);
        entityManager.removeEntities(projectilesToRemove);
    }

    private boolean isColliding(Entity a, Entity b, double collisionDist) {
        // Check if distance squared is less than minimum collision dist squared
        return a.getPos().sqDist(b.getPos()) <= collisionDist * collisionDist;
    }
}
