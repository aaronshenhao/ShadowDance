package ShadowDance.components;

/**
 * An entity with this component will just move from side to side between xMin and xMax.
 */
public class SidewaysMovementComponent extends Component {
    final int xMin;
    final int xMax;
    private int speed;

    /**
     *
     * @param xMin the minimum x bound.
     * @param xMax the maximum x bound.
     * @param speed the speed.
     */
    public SidewaysMovementComponent(int xMin, int xMax, int speed) {
        this.xMin = xMin;
        this.xMax = xMax;
        this.speed = speed;
    }

    /**
     * The minimum x-coordinate before the entity turns around.
     * @return the minimum x-coordinate.
     */
    public int getXMin() {
        return xMin;
    }

    /**
     * The maximum x-coordinate before the entity turns around.
     * @return the maximum x-coordinate.
     */
    public int getXMax() {
        return xMax;
    }

    /**
     * Gets the speed of the entity. It'll flip when it gets to the edge.
     * @returns the entity's speed.
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Sets speed of the entity. It'll flip when it gets to the edge.
     * @param speed the entity's speed.
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
