package ShadowDance.screens;

import ShadowDance.components.NoteMovementComponent;
import ShadowDance.systems.*;
import ShadowDance.*;

/**
 * Level 1 screen. Loads the GameManager with the necessary components.
 */
public class Level1Screen extends LevelScreen {
    private final static String WORLD_FILE_PATH = "res/level1.csv";
    private final static int TARGET_SCORE = 150;

    public Level1Screen() {
        super(TARGET_SCORE);
        gameManager = new GameManager(WORLD_FILE_PATH);
        gameManager.addSystems(new LoaderSystem(gameManager),
                               new NoteMovementSystem(gameManager),
                               new LaneSystem(gameManager),
                               new OutOfBoundsSystem(gameManager),
                               new RenderSystem(gameManager));
    }
}
