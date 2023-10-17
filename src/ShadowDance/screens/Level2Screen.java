package ShadowDance.screens;

import ShadowDance.systems.*;
import ShadowDance.*;

/**
 * Level 2 screen. Same as level 1, just a different world file.
 */
public class Level2Screen extends LevelScreen {
    private final static String WORLD_FILE_PATH = "res/level2.csv";
    private final static int TARGET_SCORE = 400;

    public Level2Screen() {
        super(TARGET_SCORE);
        gameManager = new GameManager(WORLD_FILE_PATH);
        gameManager.addSystems(new LoaderSystem(gameManager),
                               new NoteMovementSystem(gameManager),
                               new LaneSystem(gameManager),
                               new OutOfBoundsSystem(gameManager),
                               new RenderSystem(gameManager));
    }
}
