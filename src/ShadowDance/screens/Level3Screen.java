package ShadowDance.screens;

import ShadowDance.systems.*;
import ShadowDance.*;

/**
 * Level 3 screen. Loads different behaviours and features compared to level 1 and 2.
 */
public class Level3Screen extends LevelScreen {
    private final static String WORLD_FILE_PATH = "res/level3.csv";
    private final static int TARGET_SCORE = 350;

    public Level3Screen() {
        super(TARGET_SCORE);
        gameManager = new GameManager(WORLD_FILE_PATH);
        gameManager.addSystems(new LoaderSystem(gameManager),
                               new NoteMovementSystem(gameManager),
                               new LaneSystem(gameManager),
                               new EnemySystem(gameManager),
                               new GuardianSystem(gameManager),
                               new SidewaysMovementSystem(gameManager),
                               new MovementSystem(gameManager),
                               new CollisionSystem(gameManager),
                               new OutOfBoundsSystem(gameManager),
                               new RenderSystem(gameManager));
    }
}