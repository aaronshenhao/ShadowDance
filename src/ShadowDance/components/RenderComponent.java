package ShadowDance.components;

import ShadowDance.util.Vector2D;
import bagel.DrawOptions;
import bagel.Image;

/**
 * Contains data specific to rendering and entity, such as the sprite and draw option.
 */
public class RenderComponent extends Component {
    private final Image sprite;
    private DrawOptions drawOptions;


    /**
     * Constructs a RenderComponent with the given sprite. Ideally, this should be a reference to the sprite.
     * @param sprite the sprite.
     */
    public RenderComponent(Image sprite) {
        this.sprite = sprite;
    }

    /**
     * Constructs a RenderComponent with the given sprite, with draw options. Ideally, this should be a reference to
     * the sprite.
     * @param sprite the sprite.
     * @param drawOptions draw options.
     */
    public RenderComponent(Image sprite, DrawOptions drawOptions) {
        this.sprite = sprite;
        this.drawOptions = drawOptions;
    }

    /**
     * Returns the sprite as an Image object.
     * @return the sprite.
     */
    public Image getSprite() {
        return sprite;
    }

    /**
     * Check if there has been any draw options specified.
     * @return true if there draw options is set, otherwise false.
     */
    public boolean hasDrawOptions() {
        return drawOptions != null;
    }

    /**
     * Gets the draw options object, which can be used for effects such as rotation.
     * @return the draw options object.
     */
    public DrawOptions getDrawOptions() {
        return drawOptions;
    }
}
