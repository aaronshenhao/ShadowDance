import bagel.*;

import static java.lang.Math.max;

/**
 * Skeleton Code for SWEN20003 Project 2, Semester 2, 2023
 * Please enter your name below
 * @author
 */
public class ShadowDance extends AbstractGame  {
    private final static int WINDOW_WIDTH = 1024;
    private final static int WINDOW_HEIGHT = 768;
    private final static int SCORE_X = 30;
    private final static int SCORE_Y = 30;
    private final static String GAME_TITLE = "SHADOW DANCE";
    private final Image BACKGROUND_IMAGE = new Image("res/background.png");
    private final Font SCORE_FONT = new Font("res/FSO8BITR.ttf", 30);

    private final LaneManager laneManager = new LaneManager(this);

    private int frame = 0;
    private int score = 0;

    public ShadowDance(){
        super(WINDOW_WIDTH, WINDOW_HEIGHT, GAME_TITLE);

        laneManager.loadLevel("res/level1.csv");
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
        BACKGROUND_IMAGE.draw(Window.getWidth()/2.0, Window.getHeight()/2.0);

        laneManager.update();
        laneManager.handleInput(input);
        laneManager.render();
        frame += 1;
        SCORE_FONT.drawString("SCORE " + score, SCORE_X, SCORE_Y);
    }

    public int getFrame() {
        return frame;
    }

    public void updateScore(Scores score) {
        this.score += score.getScore();

        // Don't allow negative scores
        this.score = max(0, this.score);
    }

    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }

    public int getWindowWidth() {
        return WINDOW_WIDTH;
    }
}
