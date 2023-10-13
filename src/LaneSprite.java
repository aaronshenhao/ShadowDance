import bagel.Image;

import java.util.HashMap;
import java.util.Map;

/**
 * This enum groups each lane's sprite with their associated lane type.
 * It also contains methods for looking up the sprite, given the lane type.
 * Lane names are expected to be capitalized.
 */
public enum LaneSprite {
    LANE_UP         ("Up", "res/laneUp.png"),
    LANE_DOWN       ("Down", "res/laneDown.png"),
    LANE_LEFT       ("Left", "res/laneLeft.png"),
    LANE_RIGHT      ("Right", "res/laneRight.png"),
    LANE_SPECIAL    ("Special", "res/laneSpecial.png");
    ;
    private static final HashMap<String, Image> laneSpriteMap = new HashMap<>();

    private final String laneType;
    private final String resourcePath;

    static {
        for (LaneSprite sprite : LaneSprite.values()) {
            laneSpriteMap.put(sprite.laneType, new Image(sprite.resourcePath));
        }
    }

    LaneSprite(String laneType, String resourcePath) {
        this.laneType = laneType;
        this.resourcePath = resourcePath;
    }

    /**
     * Returns a reference to the sprite image corresponding to the lane type.
     */
    static Image getSprite(String laneType) {
        return laneSpriteMap.get(laneType);
    }
}
