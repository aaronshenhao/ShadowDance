package ShadowDance.GameSystems;
import ShadowDance.Entities.*;
import ShadowDance.GameManager;

import bagel.Image;
import bagel.Input;
import bagel.Keys;

import java.util.LinkedHashSet;

public class GuardianGameSystem extends GameSystem {
    private static final int GUARDIAN_X = 800;
    private static final int GUARDIAN_Y = 600;
    private static final int PROJECTILE_SPEED = 6;
    private static final Image GUARDIAN_SPRITE = new Image("res/guardian.png");
    private static final Image PROJECTILE_SPRITE = new Image("res/arrow.png");

    private final Guardian guardian = new Guardian(GUARDIAN_X, GUARDIAN_Y, GUARDIAN_SPRITE);
    private final LinkedHashSet<Enemy> enemies;
    private final LinkedHashSet<Projectile> projectiles;

    public GuardianGameSystem(GameManager gameManager) {
        super(gameManager);
        enemies = gameManager.getEnemies();
        projectiles = gameManager.getProjectiles();
    }

    @Override
    public void update(Input input) {
        handleInput(input);

        guardian.render();
        for(Projectile projectile : projectiles) {
            projectile.update();
            projectile.render();
        }
    }

    public void handleInput(Input input) {
        if (input.wasPressed(Keys.LEFT_SHIFT)) {
            // Fire an arrow towards the nearest enemy
            shootNearestEnemy();
        }
    }

    private void shootNearestEnemy() {
        Enemy enemy = getNearestEnemy();
        if (enemy != null) {
            // Get a vector pointing towards the enemy
            double dx = enemy.getX() - guardian.getX();
            double dy = enemy.getY() - guardian.getY();

            // Normalize the vector and set its magnitude equal to the projectile speed
            double dist = Math.sqrt(dx * dx + dy * dy);
            double vx = dx / dist * PROJECTILE_SPEED;
            double vy = dy / dist * PROJECTILE_SPEED;

            // Launch projectile towards enemy
            gameManager.addProjectile(new Projectile(guardian.getX(), guardian.getY(), vx, vy, PROJECTILE_SPRITE));
        }
    }

    private Enemy getNearestEnemy() {
        Enemy closestEnemy = null;
        double minDist = Double.POSITIVE_INFINITY;

        for (Enemy enemy : enemies) {
            // Calculate distance^2 from guardian to enemy
            double dx = guardian.getX() - enemy.getX();
            double dy = guardian.getY() - enemy.getY();
            double dist = dx * dx + dy * dy;
            if (dist < minDist) {
                closestEnemy = enemy;
                minDist = dist;
            }
        }
        return closestEnemy;
    }
}
