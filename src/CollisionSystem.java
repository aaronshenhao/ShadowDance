import java.util.ArrayList;
import java.util.LinkedHashSet;

public class CollisionSystem {
    private final ShadowDance gameManager;

    private final LinkedHashSet<Note> activeNotes;
    private final ArrayList<Enemy> enemies;
    private final ArrayList<Projectile> projectiles;

    public CollisionSystem(ShadowDance gameManager) {
        this.gameManager = gameManager;
        activeNotes = gameManager.getActiveNotes();
        enemies = gameManager.getEnemies();
        projectiles = gameManager.getProjectiles();
    }
}
