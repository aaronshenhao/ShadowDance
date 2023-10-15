package ShadowDance.Screens;

import ShadowDance.GameSystems.*;
import ShadowDance.*;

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
                new CollisionGameSystem(gameManager),
                new RenderSystem(gameManager));
    }
}