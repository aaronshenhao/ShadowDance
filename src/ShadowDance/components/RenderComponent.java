package ShadowDance.components;

import ShadowDance.util.Vector2D;
import bagel.Image;

public class RenderComponent extends Component {
    protected Vector2D position;
    protected Image sprite;

    public RenderComponent(Vector2D position, Image sprite) {
        this.position = position;
        this.sprite = sprite;
    }
}
