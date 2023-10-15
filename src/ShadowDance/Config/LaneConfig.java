package ShadowDance.Config;

import bagel.Image;
import bagel.Keys;

import java.util.HashMap;

/**
 * This enum groups each lane's sprite with their associated lane type and keybindings.
 * It also contains methods for looking up the sprite and bound key, given the lane type.
 * Lane and note names are expected to be capitalized.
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
     *
     * @param laneType the name of the lane.
     * @return the sprite corresponding to the lane.
     */
    public static Image getSprite(String laneType) {
        return laneSpriteMap.get(laneType);
    }

    /**
     * @return the lane type.
     */
    public String getLaneType() {
        return laneType;
    }

    /**
     * @return the bound key object.
     */
    public Keys getBoundKey() {
        return boundKey;
    }
}
