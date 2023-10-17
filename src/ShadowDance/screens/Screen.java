package ShadowDance.screens;

import ShadowDance.ScreenManager;
import bagel.Input;

/**
 * A screen is a top level class that encapsulates a state, such as a level, a win screen, etc.
 */
public abstract class Screen {
    protected final ScreenManager screenManager;

    public Screen(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }

    public void update(Input input) {

    }
}
