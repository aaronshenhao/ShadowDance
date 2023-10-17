package ShadowDance.systems;

import ShadowDance.EntityManager;
import ShadowDance.GameManager;
import bagel.Input;

/**
 * An abstract class for a GameSystem. A GameSystem handle's an entity's behaviour, and handles interactions
 * between entities, as well as rendering and updating it.
 * <p>
 * This decouples entities from entities, so there entities don't have to know about each other, or act upon each other.
 * Entity-entity interactions handled by systems. Each system should implement a specific behaviour or functionality.
 */
public abstract class GameSystem {
    protected final GameManager gameManager;
    protected final EntityManager entityManager;

    public GameSystem(GameManager gameManager) {
        this.gameManager = gameManager;
        this.entityManager = gameManager.getEntityManager();
    }

    abstract public void update(Input input);
}
