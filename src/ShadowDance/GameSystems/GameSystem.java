package ShadowDance.GameSystems;

import ShadowDance.GameManager;
import bagel.Input;

/**
 * An abstract class for a GameSystem. A GameSystem acts on entities, and handles interactions between entities,
 * as well sa rendering and updating them. This is to decouple entity-entity interactions to higher level classes,
 * for flexible entity interactions.
 */
public abstract class GameSystem {
    protected final GameManager gameManager;

    public GameSystem(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    abstract public void update(Input input);
}
