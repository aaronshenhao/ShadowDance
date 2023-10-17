package ShadowDance.screens;

import ShadowDance.ScreenManager;
import bagel.*;

public class EndScreen extends Screen {

    private final static String WIN_TEXT = "CLEAR!";
    private final static String LOSE_TEXT = "TRY AGAIN";
    private final static String INSTRUCTION_TEXT = "PRESS SPACE TO RETURN TO LEVEL SELECTION";

    private final static int MESESAGE_FONT_SIZE = 64;
    private final static int INSTRUCTION_FONT_SIZE = 24;
    private final static int MESSAGE_Y = 300;
    private final static int INSTRUCTION_Y = 500;

    private final static Font MESSAGE_FONT = new Font("res/FSO8BITR.ttf", MESESAGE_FONT_SIZE);
    private final static Font INSTRUCTION_FONT = new Font("res/FSO8BITR.ttf", INSTRUCTION_FONT_SIZE);

    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    private final boolean hasWon;


    public EndScreen(boolean hasWon) {
        this.hasWon = hasWon;
    }

    private void render() {
        double xMid = Window.getWidth()/2.0;
        BACKGROUND_IMAGE.draw(xMid, Window.getHeight()/2.0);

        // Decide whether to print win or lose message
        final String message;
        if (hasWon) {
            message = WIN_TEXT;
        } else {
            message = LOSE_TEXT;
        }

        // Draw centered message and instruction text
        MESSAGE_FONT.drawString(message, xMid - MESSAGE_FONT.getWidth(message)/2.0,
                MESSAGE_Y);
        INSTRUCTION_FONT.drawString(INSTRUCTION_TEXT,
                xMid - INSTRUCTION_FONT.getWidth(INSTRUCTION_TEXT)/2.0, INSTRUCTION_Y);

    }

    private void handleInput(Input input) {
        if (input.wasPressed(Keys.SPACE)) {
            ScreenManager.setScreen(new StartScreen());
        }
    }

    @Override
    public void update(Input input) {
        handleInput(input);
        render();
    }
}
