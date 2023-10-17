package ShadowDance;

import ShadowDance.config.ScoreLabel;
import ShadowDance.entities.*;
import ShadowDance.systems.GameSystem;
import ShadowDance.systems.LoaderSystem;
import bagel.*;

import java.util.*;

public class GameManager  {
    private final static int SCORE_X = 30;
    private final static int SCORE_Y = 30;
    private final static int MESSAGE_LIFETIME = 30;
    private final static int SCORE_MULTIPLIER_LIFETIME = 480;
    private final static int SCORE_FONT_SIZE = 30;
    private final static int MESSAGE_FONT_SIZE = 40;
    private final static Font SCORE_FONT = new Font("res/FSO8BITR.ttf", SCORE_FONT_SIZE);
    private final static Font MESSAGE_FONT = new Font("res/FSO8BITR.ttf", MESSAGE_FONT_SIZE);


    private int frame = 0;
    private int score = 0;
    private int scoreMultiplier = 1;
    private int speedOffset = 0;

    private String activeMessage = null;
    private boolean hasQueuedNotes = true;
    private boolean hasActiveNotes = true;

    private int activeMessageLifetime = 0;
    private int scoreMultiplierLifetime = 0;

    EntityManager entityManager;

    private final String worldFilePath;
//    private final HashMap<String, Lane> lanes = new HashMap<>();

    private final ArrayList<GameSystem> gameSystems = new ArrayList<>();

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

        SCORE_FONT.drawString("SCORE " + score, SCORE_X, SCORE_Y);

        updateMessage();
        updateScoreMultiplier();

        frame += 1;
    }

    public int getFrame() {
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

    public void updateScoreMultiplier() {
        if (scoreMultiplierLifetime > 0) {
            scoreMultiplierLifetime -= 1;
        } else {
            scoreMultiplier = 1;
        }
    }

    public void displayMessage(String message) {
        activeMessage = message;
        activeMessageLifetime = MESSAGE_LIFETIME;
    }

    private void updateMessage() {
        if (activeMessageLifetime > 0) {
            final int x = (int) ((Window.getWidth() - MESSAGE_FONT.getWidth(activeMessage))/2.0);
            final int y = (int) ((Window.getHeight() - MESSAGE_FONT_SIZE)/2.0);
            MESSAGE_FONT.drawString(activeMessage, x, y);
            activeMessageLifetime -= 1;
        }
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
}
