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

    private final String worldFilePath;

    private int frame = 0;
    private int score = 0;
    private int scoreMultiplier = 1;

    private String activeMessage = null;

    private int activeMessageLifetime = 0;
    private int scoreMultiplierLifetime = 0;

    private final PriorityQueue<Note> queuedNotes = new PriorityQueue<>();
    private final HashMap<String, Lane> lanes = new HashMap<>();
    private final Guardian guardian = null;
    private final LinkedHashSet<Enemy> enemies = new LinkedHashSet<>();
    private final LinkedHashSet<Projectile> projectiles = new LinkedHashSet<>();

    private final ArrayList<GameSystem> gameSystems = new ArrayList<>();

    public GameManager(String worldFilePath) {
        this.worldFilePath = worldFilePath;
    }

    public void addSystems(GameSystem... gameSystems) {
        this.gameSystems.addAll(Arrays.asList(gameSystems));
    }

    /**
     * Performs a state update.
     * Allows the game to exit when the escape key is pressed.
     */
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)){
            Window.close();
        }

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

    public Guardian getGuardian() {
        return guardian;
    }

    public LinkedHashSet<Enemy> getEnemies() {
        return enemies;
    }

    public LinkedHashSet<Projectile> getProjectiles() {
        return projectiles;
    }

//    public LinkedHashSet<Note> getActiveNotes() {
//        return activeNotes;
//    }
//
//    public void addActiveNote(Note note) {
//        activeNotes.add(note);
//    }
//
//    public void removeActiveNote(Note note) {
//        activeNotes.remove(note);
//    }
//
//    public void removeActiveNotes(Iterable<Note> notes) {
//        for (Note note : notes) {
//            this.activeNotes.remove(note);
//        }
//    }

    public HashMap<String, Lane> getLanes() {
        return lanes;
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

    public String getWorldFilePath() {
        return worldFilePath;
    }

    /**
     * Checks whether there are any notes left.
     * @return false if no notes left (queued and active), otherwise true.
     */
    public boolean isActive() {
        // Check no notes in lanes
        for (Lane lane : lanes.values()) {
            if (!lane.getNotes().isEmpty()) {
                return true;
            }
        }

        // Check no queued notes
        if (queuedNotes.isEmpty()) {
            return false;
        }
        return true;
    }

    public PriorityQueue<Note> getQueuedNotes() {
        return queuedNotes;
    }

    public int getScore() {
        return score;
    }
}
