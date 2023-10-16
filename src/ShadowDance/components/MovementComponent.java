package ShadowDance.components;

import ShadowDance.util.Vector2D;

/**
 * A basic 2D movement component. Currently only being used by Projectile.
 */
public class MovementComponent extends Component {
    private final Vector2D velocity;

    public MovementComponent(Vector2D velocity) {
        this.velocity = velocity;
    }

    public Vector2D getVelocity() {
        return velocity;
    }
}
