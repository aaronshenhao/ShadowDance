package ShadowDance.Config;

public enum ScoreLabel {
    PERFECT(10),
    GOOD(5),
    BAD(-1),
    MISS(-5);

    private final int score;

    ScoreLabel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
