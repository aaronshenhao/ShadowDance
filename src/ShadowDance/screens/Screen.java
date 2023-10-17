package ShadowDance.screens;

import ShadowDance.ScreenManager;
import bagel.Input;

/**
 * A screen is a top level class that encapsulates everything that is being shown on the screen currently.
 * It can be a simple message or picture, or it can run a game inside it. Ideally, the UI should be rendered in a
 * a screen, while game objects should be rendered in the game manager.
 */
public abstract class Screen {
    /**
     * This method updates the current screen. It is empty by default, as a screen can just be a single picture.
     * @param input
     */
    public void update(Input input) {

    }
}
