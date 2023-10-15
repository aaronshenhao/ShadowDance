package ShadowDance.config;

/**
 * Score labels with corresponding score values.
 */
public enum ScoreLabel {
    PERFECT(10),
    GOOD(5),
    BAD(-1),
    MISS(-5);

    private final int score;

    ScoreLabel(int score) {
        this.score = score;
    }

    /**
     * @return the score corresponding to the label.
     */
    public int getScore() {
        return score;
    }
}
