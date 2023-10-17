package ShadowDance.systems;

import ShadowDance.entities.*;

import ShadowDance.GameManager;
import ShadowDance.util.Vector2D;
import bagel.Image;
import bagel.Input;

import java.util.Random;

/**
 * A system that controls the spawning of enemies at fixed intervals.
 */
public class EnemySystem extends GameSystem {
    private static final Image ENEMY_SPRITE = new Image("res/enemy.png");
    private static final int ENEMY_MIN_X = 100;
    private static final int ENEMY_MAX_X = 900;
    private static final int ENEMY_MIN_Y = 100;
    private static final int ENEMY_MAX_Y = 500;
    private static final int DEFAULT_SPEED = 1;
    private static final int ENEMY_SPAWN_FREQ = 600;

    private final Random randomNumberGenerator = new Random();

    public EnemySystem(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Starts spawning an enemy if the set interval has elapsed.
     * @param input an input object. Unused here.
     */
    @Override
    public void update(Input input) {
        // Render enemy every number of set frames

        if ((gameManager.getFrame() + 1) % ENEMY_SPAWN_FREQ == 0) {
            spawnEnemy();
        }
    }

    private void spawnEnemy() {
        // Generate random position and speed
        Vector2D position = new Vector2D(randInt(ENEMY_MIN_X, ENEMY_MAX_X),
                                         randInt(ENEMY_MIN_Y, ENEMY_MAX_Y));
        int speed = randomNumberGenerator.nextBoolean() ? -DEFAULT_SPEED :
                DEFAULT_SPEED;

        // Generate enemy
        entityManager.addEntity(new Enemy(position, speed, ENEMY_MIN_X, ENEMY_MAX_X, ENEMY_SPRITE));
    }

    /**
     * Returns a random int between min and max bounds (inclusive).
     */
    private int randInt(int min, int max) {
        return randomNumberGenerator.nextInt(max - min + 1) + min;
    }
}
