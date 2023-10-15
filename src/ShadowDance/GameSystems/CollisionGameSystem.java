package ShadowDance.GameSystems;

import ShadowDance.Entities.*;

import ShadowDance.GameManager;
import bagel.Input;

import java.util.HashMap;
import java.util.LinkedHashSet;

public class CollisionGameSystem extends GameSystem {
    private static final int NOTE_ENEMY_COLLISION_DIST = 104;
    private static final int PROJECTILE_ENEMY_COLLISION_DIST = 62;

    private final HashMap<String, Lane> lanes;
    private final LinkedHashSet<Enemy> enemies;
    private final LinkedHashSet<Projectile> projectiles;

    public CollisionGameSystem(GameManager gameManager) {
        super(gameManager);
        lanes = gameManager.getLanes();
        enemies = gameManager.getEnemies();
        projectiles = gameManager.getProjectiles();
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
        final LinkedHashSet<Enemy> enemiesToRemove = new LinkedHashSet<>();
        final LinkedHashSet<Projectile> projectilesToRemove = new LinkedHashSet<>();

        // Check for collisions
        for (Enemy enemy : enemies) {
            for (Lane lane : lanes.values()) {
                for (Note note : lane.getNotes()) {;
                    if (isColliding(enemy, note, NOTE_ENEMY_COLLISION_DIST)) {
                        notesToRemove.add(note);
                    }
                }
            }
            for (Projectile projectile : projectiles) {
                if (isColliding(enemy, projectile, PROJECTILE_ENEMY_COLLISION_DIST)) {
                    enemiesToRemove.add(enemy);
                    projectilesToRemove.add(projectile);
                }
            }
        }

        // Remove note reference from lane
        for (Note note : notesToRemove) {
            lanes.get(note.getLaneType()).removeNote(note);
        }
        // Remove colliding entities from game manager
        gameManager.removeEnemies(enemiesToRemove);
        gameManager.removeProjectiles(projectilesToRemove);
    }

    private boolean isColliding(Entity a, Entity b, double collisionDist) {
        // Calculate distance
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();

        return dx * dx + dy * dy <= collisionDist * collisionDist;
    }
}
