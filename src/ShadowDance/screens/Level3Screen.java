package ShadowDance.screens;

import ShadowDance.systems.*;
import ShadowDance.*;

/**
 * Level 3 screen. Loads different behaviours and features compared to level 1 and 2.
 */
public class Level3Screen extends LevelScreen {
    private final static String WORLD_FILE_PATH = "res/level3.csv";
    private final static int TARGET_SCORE = 350;

    public Level3Screen(ScreenManager screenManager) {
        super(screenManager, TARGET_SCORE);
        gameManager = new GameManager(WORLD_FILE_PATH);
        gameManager.addSystems(new UpdateSystem(gameManager),
                new LaneGameSystem(gameManager),
                new EnemyGameSystem(gameManager),
                new GuardianGameSystem(gameManager),
                new SidewaysMovementSystem(gameManager),
                new MovementSystem(gameManager),
                new CollisionGameSystem(gameManager),
                new RenderSystem(gameManager));
    }
}