package ShadowDance.components;

/**
 * An entity with this component will just move from side to side between xMin and xMax.
 */
public class SideWaysMovementComponent extends Component {
    int xMin;
    int xMax;
    private int speed;

    /**
     *
     * @param xMin the minimum x bound.
     * @param xMax the maximum x bound.
     * @param speed the speed.
     */
    public SideWaysMovementComponent(int xMin, int xMax, int speed) {
        this.xMin = xMin;
        this.xMax = xMax;
        this.speed = speed;
    }

    public int getXMin() {
        return xMin;
    }

    public void setXMin(int xMin) {
        this.xMin = xMin;
    }

    public int getXMax() {
        return xMax;
    }

    public void setXMax(int xMax) {
        this.xMax = xMax;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
