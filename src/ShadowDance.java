import bagel.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;

import static java.lang.Math.max;

/**
 * Skeleton Code for SWEN20003 Project 2, Semester 2, 2023
 * Please enter your name below
 * @author
 */
public class ShadowDance extends AbstractGame  {
    private final static int WINDOW_WIDTH = 1024;
    private final static int WINDOW_HEIGHT = 768;
    private final static String GAME_TITLE = "SHADOW DANCE";
    private final static int SCORE_X = 30;
    private final static int SCORE_Y = 30;
    private final static int MESSAGE_LIFETIME = 30;
    private final static int SCORE_MULTIPLIER_LIFETIME = 480;
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    private final static int SCORE_FONT_SIZE = 30;
    private final static int MESSAGE_FONT_SIZE = 40;
    private final Font SCORE_FONT = new Font("res/FSO8BITR.ttf", SCORE_FONT_SIZE);
    private final Font MESSAGE_FONT = new Font("res/FSO8BITR.ttf", MESSAGE_FONT_SIZE);

    private int frame = 0;
    private int score = 0;
    private int scoreMultiplier = 1;

    private String activeMessage = null;

    private int activeMessageLifetime = 0;
    private int scoreMultiplierLifetime = 0;

    private final LinkedHashSet<Note> notes = new LinkedHashSet<>();
    private final Guardian guardian = null;
    private final LinkedHashSet<Enemy> enemies = new LinkedHashSet<>();
    private final LinkedHashSet<Projectile> projectiles = new LinkedHashSet<>();

    private final LaneSystem laneSystem = new LaneSystem(this);
    private final EnemySystem enemySystem = new EnemySystem(this);
    private final GuardianSystem guardianSystem = new GuardianSystem(this);
    private final CollisionSystem collisionSystem = new CollisionSystem(this);

    public ShadowDance(){
        super(WINDOW_WIDTH, WINDOW_HEIGHT, GAME_TITLE);

        laneSystem.loadLevel("res/custom_test.csv");
    }

    /**
     * The entry point for the program.
     */
    public static void main(String[] args) {
        ShadowDance game = new ShadowDance();
        game.run();
    }

    /**
     * Performs a state update.
     * Allows the game to exit when the escape key is pressed.
     */
    @Override
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)){
            Window.close();
        }
        BACKGROUND_IMAGE.draw(WINDOW_WIDTH/2.0, WINDOW_HEIGHT/2.0);

        laneSystem.update(input);
        enemySystem.update();
        guardianSystem.update(input);
        collisionSystem.update();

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
            final int x = (int) ((WINDOW_WIDTH - MESSAGE_FONT.getWidth(activeMessage))/2.0);
            final int y = (int) ((WINDOW_HEIGHT - MESSAGE_FONT_SIZE)/2.0);
            MESSAGE_FONT.drawString(activeMessage, x, y);
            activeMessageLifetime -= 1;
        }
    }

    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }

    public int getWindowWidth() {
        return WINDOW_WIDTH;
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

    public Guardian getGuardian() {
        return guardian;
    }

    public LinkedHashSet<Enemy> getEnemies() {
        return enemies;
    }

    public LinkedHashSet<Projectile> getProjectiles() {
        return projectiles;
    }

    public LinkedHashSet<Note> getNotes() {
        return notes;
    }

    public void addNote(Note note) {
        notes.add(note);
    }

    public void removeNote(Note note) {
        notes.remove(note);
    }

    public void removeNotes(Iterable<Note> notes) {
        for (Note note : notes) {
            this.notes.remove(note);
        }
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public void removeEnemy(Enemy enemy) {
        enemies.remove(enemy);
    }

    public void removeEnemies(Iterable<Enemy> enemies) {
        for (Enemy enemy : enemies) {
            this.enemies.remove(enemy);
        }
    }

    public void addProjectile(Projectile projectile) {
        projectiles.add(projectile);
    }

    public void removeProjectile(Projectile projectile) {
        projectiles.remove(projectile);
    }

    public void removeProjectiles(Iterable<Projectile> projectiles) {
        for (Projectile projectile : projectiles) {
            this.projectiles.remove(projectile);
        }
    }
}
