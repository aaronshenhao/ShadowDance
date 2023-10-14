import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;

public class CollisionSystem {
    private static final int NOTE_ENEMY_COLLISION_DIST = 104;
    private static final int PROJECTILE_ENEMY_COLLISION_DIST = 62;

    private final ShadowDance gameManager;

    private final LinkedHashSet<Note> activeNotes;
    private final LinkedHashSet<Enemy> enemies;
    private final LinkedHashSet<Projectile> projectiles;

    public CollisionSystem(ShadowDance gameManager) {
        this.gameManager = gameManager;
        activeNotes = gameManager.getNotes();
        enemies = gameManager.getEnemies();
        projectiles = gameManager.getProjectiles();
    }

    public void update() {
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
            for (Note note : activeNotes) {;
                if (isColliding(enemy, note, NOTE_ENEMY_COLLISION_DIST)) {
                    notesToRemove.add(note);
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
            note.getNoteComponent().getLane().removeNote(note);
        }
        // Remove colliding entities from game manager
        gameManager.removeNotes(notesToRemove);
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
