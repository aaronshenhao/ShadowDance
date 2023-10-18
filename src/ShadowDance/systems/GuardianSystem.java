package ShadowDance.systems;

import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.PositionComponent;
import ShadowDance.components.SidewaysMovementComponent;
import ShadowDance.entities.*;
import ShadowDance.GameManager;

import ShadowDance.util.Vector2D;
import bagel.Image;
import bagel.Input;
import bagel.Keys;

/**
 * This system controls the guardian's firing of projectiles at enemies, as well as creating the guardian. Enemies are
 * identified by entities that contain a SidewaysMovementComponent. The player can fire a projectile by pressing the
 * left shift key.
 */
public class GuardianSystem extends GameSystem {
    private static final int GUARDIAN_X = 800;
    private static final int GUARDIAN_Y = 600;
    private static final int PROJECTILE_SPEED = 6;
    private static final Image GUARDIAN_SPRITE = new Image("res/guardian.png");
    private static final Image PROJECTILE_SPRITE = new Image("res/arrow.png");

    private final Guardian guardian;
    private final TrackedEntitiesSet enemies;

    public GuardianSystem(GameManager gameManager) {
        super(gameManager);

        // Create a guardian, and get enemies.
        guardian = new Guardian(new Vector2D(GUARDIAN_X, GUARDIAN_Y), GUARDIAN_SPRITE);
        entityManager.addEntity(guardian);

        enemies = entityManager.trackEntitiesWith(SidewaysMovementComponent.class);
    }

    /**
     * Controls the firing of projectile when the fire key is pressed.
     * @param input the input object.
     */
    @Override
    public void update(Input input) {
        handleInput(input);
    }

    private void handleInput(Input input) {
        if (input.wasPressed(Keys.LEFT_SHIFT)) {
            // Fire an arrow towards the nearest enemy
            shootNearestEnemy();
        }
    }

    private void shootNearestEnemy() {
        Entity enemy = getNearestEnemy();
        if (enemy != null) {
            Vector2D origin = guardian.getComponent(PositionComponent.class).getPos();
            Vector2D velocity = enemy.getComponent(PositionComponent.class).getPos().sub(origin).setMag(PROJECTILE_SPEED);

            // Launch projectile towards enemy
            entityManager.addEntity(new Projectile(origin, velocity, PROJECTILE_SPRITE));
        }
    }

    private Entity getNearestEnemy() {
        Entity closestEnemy = null;
        double minDist2 = Double.POSITIVE_INFINITY;

        for (Entity enemy : enemies) {
            // Check if enemy is closest
            Vector2D guardianPos = guardian.getComponent(PositionComponent.class).getPos();
            Vector2D enemyPos = enemy.getComponent(PositionComponent.class).getPos();

            double dist2 = guardianPos.sqDistTo(enemyPos);
            if (dist2 < minDist2) {
                closestEnemy = enemy;
                minDist2 = dist2;
            }
        }
        return closestEnemy;
    }
}
