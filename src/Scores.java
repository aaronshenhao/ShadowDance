public enum Scores {
    PERFECT(10),
    GOOD(5),
    BAD(-1),
    MISS(-5);

    private final int score;

    Scores(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
