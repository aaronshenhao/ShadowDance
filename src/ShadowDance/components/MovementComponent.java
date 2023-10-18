package ShadowDance.components;

import ShadowDance.util.Vector2D;

/**
 * A basic 2D movement component. Currently only being used by Projectile.
 */
public class MovementComponent extends Component {
    private final Vector2D velocity;

    /**
     * Creates the movement component, given a velocity vector.
     * @param velocity 2D velocity vector.
     */
    public MovementComponent(Vector2D velocity) {
        this.velocity = velocity;
    }

    /**
     * Returns a reference to the velocity.
     * @return the velocity.
     */
    public Vector2D getVelocity() {
        return velocity;
    }

    /**
     * Sets the velocity to the given x and y values.
     * @param x the x value.
     * @param y the y value.
     */
    public void setVelocity(double x, double y) {
        velocity.set(x, y);
    }
}
