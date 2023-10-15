package ShadowDance;

/**
 * Helper class for 2D vectors.
 */
public class Vector2D {
    private double x = 0;
    private double y = 0;

    public Vector2D() {
    }

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculates distance to the given vector.
     * @param vector the other vector.
     */
    public double dist(Vector2D vector) {
        return Math.sqrt(Math.pow((vector.x - x), 2) + Math.pow((vector.y - y), 2));
    }

    public double getX() {
        return x;
    }

    /**
     * Sets the x-coordinate
     * @param x the x coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the y-coordinate.
     * @return the y-coordinate.
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the y-coordinate.
     * @param y the y-coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}
