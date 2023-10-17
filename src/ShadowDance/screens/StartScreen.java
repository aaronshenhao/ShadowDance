package ShadowDance.screens;

import ShadowDance.ScreenManager;
import bagel.*;

public class StartScreen extends Screen {
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    private final static String GAME_TITLE = "SHADOW DANCE";
    private final static String INSTRUCTION_TEXT = "SELECT LEVELS WITH\n\n     NUMBER KEYS\n\n\n        1   2   3";
    private final static int TITLE_X = 220;
    private final static int TITLE_Y = 250;
    private final static int INSTRUCTION_X_OFFSET = 100;
    private final static int INSTRUCTION_Y_OFFSET = 190;


    private final static int TITLE_FONT_SIZE = 64;
    private final static int INSTRUCTION_FONT_SIZE = 24;

    private final static Font TITLE_FONT = new Font("res/FSO8BITR.ttf", TITLE_FONT_SIZE);
    private final static Font INSTRUCTION_FONT = new Font("res/FSO8BITR.ttf", INSTRUCTION_FONT_SIZE);

    public StartScreen(ScreenManager screenManager) {
        super(screenManager);
    }

    private void render() {
        BACKGROUND_IMAGE.draw(Window.getWidth()/2.0, Window.getHeight()/2.0);
        TITLE_FONT.drawString(GAME_TITLE, TITLE_X, TITLE_Y);
        INSTRUCTION_FONT.drawString(INSTRUCTION_TEXT, TITLE_X + INSTRUCTION_X_OFFSET,
                TITLE_Y + INSTRUCTION_Y_OFFSET);

    }

    private void handleInput(Input input) {
        if (input.wasPressed(Keys.NUM_1)) {
            screenManager.setScreen(new Level1Screen(screenManager));
        } else if (input.wasPressed(Keys.NUM_2)) {
            screenManager.setScreen(new Level2Screen(screenManager));
        } else if (input.wasPressed(Keys.NUM_3)) {
            screenManager.setScreen(new Level3Screen(screenManager));
        }
    }

    @Override
    public void update(Input input) {
        handleInput(input);
        render();
    }
}

