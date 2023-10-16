package ShadowDance.systems;
import ShadowDance.EntityManager;
import ShadowDance.entities.*;
import ShadowDance.GameManager;

import ShadowDance.util.Vector2D;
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

    private final Guardian guardian = new Guardian(new Vector2D(GUARDIAN_X, GUARDIAN_Y), GUARDIAN_SPRITE);
    private final LinkedHashSet<Enemy> enemies;

    public GuardianGameSystem(GameManager gameManager) {
        super(gameManager);
//        gameManager.setGuardian(guardian);
        enemies = gameManager.getEnemies();
        EntityManager.addEntity(guardian);
    }

    @Override
    public void update(Input input) {
        handleInput(input);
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
            Vector2D origin = guardian.getPos();
            Vector2D velocity = enemy.getPos().sub(origin).setMag(PROJECTILE_SPEED);

            // Launch projectile towards enemy
            gameManager.addProjectile(new Projectile(origin, velocity, PROJECTILE_SPRITE));
        }
    }

    private Enemy getNearestEnemy() {
        Enemy closestEnemy = null;
        double minDist2 = Double.POSITIVE_INFINITY;

        for (Enemy enemy : enemies) {
            // Check if enemy is closest
            double dist2 = guardian.getPos().sqDist(enemy.getPos());
            if (dist2 < minDist2) {
                closestEnemy = enemy;
                minDist2 = dist2;
            }
        }
        return closestEnemy;
    }
}
