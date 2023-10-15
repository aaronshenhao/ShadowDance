package ShadowDance.GameSystems;

import ShadowDance.Entities.*;

import ShadowDance.GameManager;
import bagel.Image;
import bagel.Input;

import java.util.LinkedHashSet;
import java.util.Random;

public class EnemyGameSystem extends GameSystem {
    private static final Image ENEMY_SPRITE = new Image("res/enemy.png");
    private static final int ENEMY_MIN_X = 100;
    private static final int ENEMY_MAX_X = 900;
    private static final int ENEMY_MIN_Y = 100;
    private static final int ENEMY_MAX_Y = 500;
    private static final int DEFAULT_SPEED = 1;
    private static final int ENEMY_SPAWN_FREQ = 600; // TODO: Temp value

    private final LinkedHashSet<Enemy> enemies;
    private final Random randomNumberGenerator = new Random();

    public EnemyGameSystem(GameManager gameManager) {
        super(gameManager);
        enemies = gameManager.getEnemies();
    }

    @Override
    public void update(Input input) {
        // Render enemy every number of set frames

        if ((gameManager.getFrame() + 1) % ENEMY_SPAWN_FREQ == 0) {
            spawnEnemy();
        }

        updateAndRenderEnemies();
    }

    private void updateAndRenderEnemies() {
        for (Enemy enemy : enemies) {
            enemy.update();
            enemy.render();
        }
    }

    private void spawnEnemy() {
        // Select random coordinates and speed
        int x = randInt(ENEMY_MIN_X, ENEMY_MAX_X);
        int y = randInt(ENEMY_MIN_Y, ENEMY_MAX_Y);
        int speed = randomNumberGenerator.nextBoolean() ? -DEFAULT_SPEED : DEFAULT_SPEED;

        // Generate enemy
        enemies.add(new Enemy(x, y, speed, ENEMY_MIN_X, ENEMY_MAX_X, ENEMY_SPRITE));
    }

    /**
     * Returns a random int between min and max bounds (inclusive).
     */
    private int randInt(int min, int max) {
        return randomNumberGenerator.nextInt(max - min + 1) + min;
    }
}
