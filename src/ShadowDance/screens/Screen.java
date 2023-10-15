package ShadowDance.screens;

import ShadowDance.ScreenManager;
import bagel.Input;

public abstract class Screen {
    protected final ScreenManager screenManager;

    public Screen(ScreenManager screenManager) {
        this.screenManager = screenManager;
    }

    public void update(Input input) {

    }
}
