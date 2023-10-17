package ShadowDance;

import ShadowDance.screens.*;
import bagel.Input;

/**
 * The screen manager is a top level class that keeps track of the current screen object being displayed. It has
 * static methods for changing screens.
 */
public class ScreenManager {
    private static Screen screen;

    /**
     * Updates the current screen.
     * @param input and input object.
     */
    public static void update(Input input) {
        screen.update(input);
    }

    /**
     * Sets the current screen being displayed.
     * @param screen the current screen.
     */
    public static void setScreen(Screen screen) {
        ScreenManager.screen = screen;
    }
}
