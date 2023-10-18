package ShadowDance;

import ShadowDance.config.ScoreLabel;
import ShadowDance.systems.GameSystem;
import bagel.*;

import java.util.*;

/**
 * The central class that is responsible for this game. It maintains a list of systems which it calls on each frame,
 * as well as holding the entity manager. It has a list of flags, such as whether there are any notes remaining.
 * It also keeps track of game variables such as the score. Ideally, it should be a state manager, which can hold
 * arbitrary values of any kind.
 */
public class GameManager  {
    private final static int MESSAGE_LIFETIME = 30;
    private final static int SCORE_MULTIPLIER_LIFETIME = 480;

    private long frame = 0;
    private int score = 0;
    private int scoreMultiplier = 1;
    private int speedOffset = 0;

    private String activeMessage = null;
    private boolean hasQueuedNotes = true;
    private boolean hasActiveNotes = true;

    private int activeMessageLifetime = 0;
    private int scoreMultiplierLifetime = 0;

    private final EntityManager entityManager;
    private final ArrayList<GameSystem> gameSystems = new ArrayList<>();

    private final String worldFilePath;

    /**
     * Creates a game manager, with the world file path for a given level.
     * @param worldFilePath
     */
    public GameManager(String worldFilePath) {
        entityManager = new EntityManager();
        this.worldFilePath = worldFilePath;
    }

    /**
     * Loads the systems into the game
     * @param gameSystems
     */
    public void addSystems(GameSystem... gameSystems) {
        this.gameSystems.addAll(Arrays.asList(gameSystems));
    }

    /**
     * Performs a state update.
     * Allows the game to exit when the escape key is pressed.
     */
    public void update(Input input) {
        // Update all systems
        for (GameSystem gameSystem : gameSystems) {
            gameSystem.update(input);
        }

        // Updates the score multiplier lifetime
        if (scoreMultiplierLifetime > 0) {
            scoreMultiplierLifetime -= 1;
        } else {
            scoreMultiplier = 1;
        }
        // Updates the message lifetime
        if (activeMessageLifetime > 0) {
            activeMessageLifetime -= 1;
        }
        frame += 1;

    }

    /**
     * Gets the current frame number. Starts from 0.
     * @return the current frame number.
     */
    public long getFrame() {
        return frame;
    }

    /**
     * Updates the score based on pre-defined scores.
     * @param score An enum that associates each score type with its point value.
     */
    public void updateScore(ScoreLabel score) {
        // Apply score multiplier and update score
        this.score += scoreMultiplier * score.getScore();

        // Display message corresponding to score
        displayMessage(score.toString());
    }

    /**
     * Displays a score for a temporary period.
     * @param message the message to display.
     */
    public void displayMessage(String message) {
        activeMessage = message;
        activeMessageLifetime = MESSAGE_LIFETIME;
    }

    /**
     * Gets the current window height.
     * @return the window height, in pixels.
     */
    public int getWindowHeight() {
        return Window.getHeight();
    }

    /**
     * Gets the current window width.
     * @return the window width, in pixels.
     */
    public int getWindowWidth() {
        return Window.getWidth() ;
    }

    /** Doubles all scores (positive and negative). Effects stack.
     */
    public void doubleScore() {
        scoreMultiplier *= 2;

        // Reset score multiplier lifetime
        scoreMultiplierLifetime = SCORE_MULTIPLIER_LIFETIME;
    }

    /**
     * Used to increase the score. Can be negative.
     * @param score the score to increase by.
     */
    public void incScore(int score) {
        this.score += score;
    }

    /**
     * Checks whether there are any notes left.
     * @return false if no notes left (queued and active), otherwise true.
     */
    public boolean isActive() {
        return hasQueuedNotes || hasActiveNotes;
    }

    /**
     * Gets the score.
     * @return gets the score of the game.
     */
    public int getScore() {
        return score;
    }

    /**
     * Gets the entity manager.
     * @return gets the current entity manager.
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }

    /**
     * Gets the path to the world file, that has data for the current level.
     * @return the path to the world file.
     */
    public String getWorldFilePath() {
        return worldFilePath;
    }

    /**
     * Gets the current speed offset applied in the game.
     * @returns the speed offset, in pixels per frame.
     */
    public int getSpeedOffset() {
        return speedOffset;
    }

    /**
     * Sets the current speed offset applied in the game.
     * @param speedOffset the speed offset, in pixels per frame.
     */
    public void setSpeedOffset(int speedOffset) {
        this.speedOffset = speedOffset;
    }

    /**
     * Sets a flag that shows if there are any notes that are yet to come.
     * @param value true if there are still queued notes, otherwise false.
     */
    public void setHasQueuedNotes(boolean value) {
        hasQueuedNotes = value;
    }

    /**
     * Sets a flag that shows if there are any active notes in lanes.
     * @param value true if there are any notes in lanes, otherwise false.
     */
    public void setHasActiveNotes(boolean value) {
        hasActiveNotes = value;
    }

    /**
     * Gets the last or current active message, if there is one.
     * @return the last or current active message.
     */
    public String getActiveMessage() {
        return activeMessage;
    }

    /**
     * Gets the amount of time remaining to display a message.
     * @return the message's remaining lifetime, in frames.
     */
    public int getActiveMessageLifetime() {
        return activeMessageLifetime;
    }
}
