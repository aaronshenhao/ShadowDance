package ShadowDance.Config;

import bagel.Image;
import bagel.Keys;

import java.util.HashMap;

/**
 * This enum groups each lane's sprite with their associated lane type and keybindings.
 * It also contains methods for looking up the sprite and bound key, given the lane type.
 * ShadowDance.ShadowDance.Entities.Lane names are expected to be capitalized.
 */
public enum LaneConfig {
    LANE_UP         ("Up", "res/laneUp.png", Keys.UP),
    LANE_DOWN       ("Down", "res/laneDown.png", Keys.DOWN),
    LANE_LEFT       ("Left", "res/laneLeft.png", Keys.LEFT),
    LANE_RIGHT      ("Right", "res/laneRight.png", Keys.RIGHT),
    LANE_SPECIAL    ("Special", "res/laneSpecial.png", Keys.SPACE);
    ;
    private static final HashMap<String, Image> laneSpriteMap = new HashMap<>();

    private final String laneType;
    private final String resourcePath;
    private final Keys boundKey;

    static {
        for (LaneConfig sprite : LaneConfig.values()) {
            laneSpriteMap.put(sprite.laneType, new Image(sprite.resourcePath));
        }
    }

    LaneConfig(String laneType, String resourcePath, Keys boundKey) {
        this.laneType = laneType;
        this.resourcePath = resourcePath;
        this.boundKey = boundKey;
    }

    /**
     * Returns a reference to the sprite image corresponding to the lane type.
     */
    public static Image getSprite(String laneType) {
        return laneSpriteMap.get(laneType);
    }

    public String getLaneType() {
        return laneType;
    }

    public Keys getBoundKey() {
        return boundKey;
    }
}
