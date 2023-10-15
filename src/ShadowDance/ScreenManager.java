package ShadowDance;

import ShadowDance.screens.*;
import bagel.Input;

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
