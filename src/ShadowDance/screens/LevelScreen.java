package ShadowDance.screens;

import ShadowDance.*;

import bagel.*;

/**
 * A LevelScreen represents the current level's screen. It contains a GameManager object, which handles the game.
 * It will switch to one of the end screens once the game is no longer active. It will use the given target score
 * to decide whether to switch to a win or lose screen.
 */
public abstract class LevelScreen extends Screen {
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");

    private final static int MESSAGE_LIFETIME = 30;
    private final static int MESSAGE_FONT_SIZE = 40;
    private final static Font MESSAGE_FONT = new Font("res/FSO8BITR.ttf", MESSAGE_FONT_SIZE);

    private final static int SCORE_X = 30;
    private final static int SCORE_Y = 30;
    private final static int SCORE_FONT_SIZE = 30;
    private final static Font SCORE_FONT = new Font("res/FSO8BITR.ttf", SCORE_FONT_SIZE);

    protected final int targetScore;
    protected GameManager gameManager;

    /**
     * Constructs a level's screen. It will transition to the end screen when the target score is reached.
     * @param targetScore the target score.
     */
    public LevelScreen(int targetScore) {
        this.targetScore = targetScore;
    }

    /**
     * Renders the background, runs the game, and renders a basic UI (score and messages).
     * @param input an input object.
     */
    public void update(Input input) {
        // Pause function for testing purposes
        if (input.wasPressed(Keys.TAB)) {
            return;
        }

        checkWinLose();

        BACKGROUND_IMAGE.draw(Window.getWidth()/2.0, Window.getHeight()/2.0);

        gameManager.update(input);

        SCORE_FONT.drawString("SCORE " + gameManager.getScore(), SCORE_X, SCORE_Y);
        displayMessage();
    }

    /**
     * Displays a message if there is one.
     */
    private void displayMessage() {
        if (gameManager.getActiveMessageLifetime() > 0) {
            String message = gameManager.getActiveMessage();
            final int x = (int) ((Window.getWidth() - MESSAGE_FONT.getWidth(message))/2.0);
            final int y = (int) ((Window.getHeight() - MESSAGE_FONT_SIZE)/2.0);
            MESSAGE_FONT.drawString(message, x, y);
        }
    }

    /**
     * Asks game manager whether game is active. Changes screen and evaluates win/lose.
     */
    protected void checkWinLose() {
        if (gameManager.isActive()) {
            return;
        }
        // Change to win or lose screen if game has ended.
        if (gameManager.getScore() < targetScore) {
            ScreenManager.setScreen(new EndScreen(false));
        } else {
            ScreenManager.setScreen(new EndScreen(true));
        }
    }

}
