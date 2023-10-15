package ShadowDance.GameSystems;

import ShadowDance.GameManager;
import bagel.Input;

public abstract class GameSystem {
    protected final GameManager gameManager;

    public GameSystem(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    abstract public void update(Input input);
}
