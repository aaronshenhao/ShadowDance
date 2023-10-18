package ShadowDance.util;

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
     * Adds the other vector to this vector.
     * @param vector the other vector.
     * @return this vector after the operation.
     */
    public Vector2D add(Vector2D vector) {
        add(vector.x, vector.y);
        return this;
    }

    /**
     * Adds the given x and y values to this vector.
     * @param x the x value.
     * @param y the y value.
     * @return this vector after the operation.
     */
    public Vector2D add(double x, double y) {
        this.x += x;
        this.y += y;
        return this;
    }

    /**
     * Subtracts the given vector from this vector.
     * @param vector the other vector.
     * @return this vector after the operation.
     */
    public Vector2D sub(Vector2D vector) {
        sub(vector.x, vector.y);
        return this;
    }

    /**
     * Subtracts the given x and y values to this vector.
     * @param x the x value.
     * @param y the y value.
     * @return this vector after the operation.
     */
    public Vector2D sub(double x, double y) {
        this.x -= x;
        this.y -= y;
        return this;
    }

    /**
     * Multiplies all components by a factor.
     * @param factor the factor to multiply by.
     * @return this vector after the operation.
     */
    public Vector2D mult(double factor) {
        this.x *= factor;
        this.y *= factor;
        return this;
    }

    /**
     * Divides all components by a factor.
     * @param factor the factor to divide by.
     * @return this vector after the operation.
     */
    public Vector2D div(double factor) {
        this.x /= factor;
        this.y /= factor;
        return this;
    }

    /**
     * Normalizes this vector and returns it.
     */
    public Vector2D norm() {
        // Divide by the magnitude
        div(getMag());
        return this;
    }

    /**
     * Gets the magnitude of this vector.
     * @return the magnitude.
     */
    public double getMag() {
        return Math.sqrt(this.x * this.x + this.y * this.y);
    }

    /**
     * Sets the magnitude of this vector and returns it.
     * @param magnitude the new magnitude.
     * @return this vector after the operation.
     */
    public Vector2D setMag(double magnitude) {
        norm();
        mult(magnitude);
        return this;
    }

    /**
     * Gets the x-coordinate.
     * @return the x-coordinate.
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the x-coordinate
     * @param x the x coordinate.
     */
    public void setX(double x) {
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
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Calculates the angle, with a range of -pi to pi radians.
     * @return the angle in radians.
     */
    public double getAngle() {
        return Math.atan2(this.y, this.x);
    }

    /**
     * Calculates distance to the given vector.
     * @param vector the other vector.
     */
    public double distTo(Vector2D vector) {
        return Math.sqrt(sqDistTo(vector));
    }

    /**
     * Calculates the squared distance to the given vector. Use this
     * @param vector the other vector.
     */
    public double sqDistTo(Vector2D vector) {
        double dx = vector.x - x;
        double dy = vector.y - y;
        return dx * dx + dy * dy;
    }

    /**
     * Sets each component to the given x and y values.
     * @param x the x value.
     * @param y the y value.
     */
    public void set(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Copies the given vector's x and y values into this vector.
     * @param vector the other vector.
     */
    public void set(Vector2D vector) {
        this.x = vector.x;
        this.y = vector.y;
    }

    /**
     * Creates a new vector identical to this one.
     * @return the new vector.
     */
    public Vector2D copy() {
        return new Vector2D(x, y);
    }
}
