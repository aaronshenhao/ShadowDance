package ShadowDance.systems;

import ShadowDance.EntityManager;
import ShadowDance.GameManager;
import bagel.Input;

/**
 * An abstract class for a GameSystem. A GameSystem handles an entity's behaviour, interactions with other entities, as
 * well as functions such as rendering. It can be added or removed to the game manager to add or remove a specific
 * behaviour or function.
 * <p>
 * This allows decoupling between entities, and also provides a centralized way to implement a functionality on
 * entities with a given set of components. Behaviours can be added or removed to entity by simply attaching components,
 * and writing a system to act upon the components. This way, an entity does not need to be modified in order to add
 * or remove a behaviour. For example, if we wanted to make the guardian move side to side, we could just give it a
 * SidewaysMovementComponent upon initializing. The SidewaysMovementSystem will automatically detect the guardian and
 * apply the behaviour.
 */
public abstract class GameSystem {
    protected final GameManager gameManager;
    protected final EntityManager entityManager;

    /**
     * Initializes the game system, and internally stores a reference to the game and entity managers.
     * @param gameManager the game manager.
     */
    public GameSystem(GameManager gameManager) {
        this.gameManager = gameManager;
        this.entityManager = gameManager.getEntityManager();
    }

    abstract public void update(Input input);
}
