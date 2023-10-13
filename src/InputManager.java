import bagel.Input;
import bagel.Keys;

/**
 * This class decouples input handling from Bagel.
 */
public class InputManager {
    private final ShadowDance gameManager;

    public InputManager(ShadowDance gameManager) {
        this.gameManager = gameManager;
    }

}
