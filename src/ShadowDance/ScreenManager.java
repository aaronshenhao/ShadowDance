package ShadowDance;

import ShadowDance.screens.*;
import bagel.Input;

/**
 * Top level class for all screens to refer to. Has a method for setting screens.
 */
public class ScreenManager {

    private Screen screen;

    public ScreenManager() {
        screen = new StartScreen(this);
    }

    public void update(Input input) {
        screen.update(input);
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
}
