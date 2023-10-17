package ShadowDance;

import ShadowDance.config.ScoreLabel;
import ShadowDance.entities.*;
import ShadowDance.systems.GameSystem;
import ShadowDance.systems.LoaderSystem;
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

    EntityManager entityManager;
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

    public void addSystems(GameSystem... gameSystems) {
        this.gameSystems.addAll(Arrays.asList(gameSystems));
    }

    /**
     * Performs a state update.
     * Allows the game to exit when the escape key is pressed.
     */
    public void update(Input input) {
        for (GameSystem gameSystem : gameSystems) {
            gameSystem.update(input);
        }

        updateScoreMultiplier();

        frame += 1;

        if (activeMessageLifetime > 0) {
            activeMessageLifetime -= 1;
        }
    }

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

    private void updateScoreMultiplier() {
        if (scoreMultiplierLifetime > 0) {
            scoreMultiplierLifetime -= 1;
        } else {
            scoreMultiplier = 1;
        }
    }

    /**
     * Displays a score for a temporary period.
     * @param message the message to display.
     */
    public void displayMessage(String message) {
        activeMessage = message;
        activeMessageLifetime = MESSAGE_LIFETIME;
    }

    public int getWindowHeight() {
        return Window.getHeight();
    }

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

    public int getScore() {
        return score;
    }

    public EntityManager getEntityManager() {
        return entityManager;
    }

    public String getWorldFilePath() {
        return worldFilePath;
    }

    public int getSpeedOffset() {
        return speedOffset;
    }

    public void setSpeedOffset(int speedOffset) {
        this.speedOffset = speedOffset;
    }

    public boolean hasQueuedNotes() {
        return hasQueuedNotes;
    }

    public boolean hasActiveNotes() {
        return hasActiveNotes;
    }

    public void setHasQueuedNotes(boolean value) {
        hasQueuedNotes = value;
    }

    public void setHasActiveNotes(boolean value) {
        hasActiveNotes = value;
    }

    public String getActiveMessage() {
        return activeMessage;
    }

    public int getActiveMessageLifetime() {
        return activeMessageLifetime;
    }
}
