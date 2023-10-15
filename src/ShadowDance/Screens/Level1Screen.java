package ShadowDance.Screens;

import ShadowDance.GameSystems.*;
import ShadowDance.*;

public class Level1Screen extends LevelScreen {
    private final static String WORLD_FILE_PATH = "res/level1.csv";
    private final static int TARGET_SCORE = 150;

    public Level1Screen(ScreenManager screenManager) {
        super(screenManager, TARGET_SCORE);
        gameManager = new GameManager(WORLD_FILE_PATH);
        gameManager.addSystems(new UpdateSystem(gameManager),
                new LaneGameSystem(gameManager),
                new RenderSystem(gameManager));
    }
}
