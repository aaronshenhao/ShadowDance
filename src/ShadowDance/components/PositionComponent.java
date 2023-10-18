package ShadowDance.components;

import ShadowDance.util.Vector2D;

/**
 * This component store's an entity's position. The reason for not putting positional data in the Entity class is
 * because it will make an Entity depend on a position class. For example, if we wanted the game to be in 3D instead,
 * we'd have to modify the Entity class, which makes reduces extensibility.
 */
public class PositionComponent extends Component {
    protected Vector2D position = new Vector2D();

    public PositionComponent(Vector2D position) {
        this.position = position;
    }

    /**
     * Returns a copy of the position vector. Returning a copy reduces weird bugs.
     * @return a copy of the position vector.
     */
    public Vector2D getPos() {
        return position.copy();
    }

    /**
     * Adds the given vector to the current position.
     * @param vec a vector.
     */
    public void add(Vector2D vec) {
        position.add(vec);
    }

    /**
     * Adds the given coordinates to the current position.
     * @param x the x-coordinate.
     * @param y the y-coordinate.
     */
    public void add(double x, double y) {
        position.add(x, y);
    }

    /**
     * Returns the x-coordinate of the position.
     * @return the x-coordinate.
     */
    public double getX() {
        return position.getX();
    }

    /**
     * Returns the y-coordinate of the position.
     * @return the y-coordinate.
     */
    public double getY() {
        return position.getY();
    }

    /**
     * Sets the x-coordinate of the position.
     * @param x the x-coordinate.
     */
    public void setX(double x) {
        position.setX(x);
    }

    /**
     * Sets the y-coordinate of the position.
     * @param y the y-coordinate.
     */
    public void setY(double y) {
        position.setY(y);
    }
}
