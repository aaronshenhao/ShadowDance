package ShadowDance.screens;

import ShadowDance.*;

import bagel.Image;
import bagel.Input;
import bagel.Window;

/**
 * A LevelScreen represents the current level's screen. It contains a GameManager object, which handles the game.
 * This class also checks for the win conditions.
 */
public abstract class LevelScreen extends Screen {
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    protected final int targetScore;

    protected GameManager gameManager;

    public LevelScreen(ScreenManager screenManager, int targetScore) {
        super(screenManager);
        this.targetScore = targetScore;
    }

    public void update(Input input) {
        checkWinLose();
        BACKGROUND_IMAGE.draw(Window.getWidth()/2.0, Window.getHeight()/2.0);
        gameManager.update(input);
    }

    private void checkWinLose() {
        if (gameManager.isActive()) {
            return;
        }
        // Change to win or lose screen if game has ended.
        if (gameManager.getScore() < targetScore) {
            screenManager.setScreen(new EndScreen(screenManager, false));
        } else {
            screenManager.setScreen(new EndScreen(screenManager, true));
        }
    }

}
