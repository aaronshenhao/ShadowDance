package ShadowDance.Config;

import bagel.Image;

import java.util.HashMap;
import java.util.Map;

/**
 * This enum groups each note's sprite with their associated lanes and note types.
 * It also contains methods for looking up the sprite, given the lane and note type.
 * ShadowDance.ShadowDance.Entities.Lane and note names are expected to be capitalized.
 */
public enum NoteConfig {
    NOTE_UP("Up", "Normal", "res/noteUp.png"),
    NOTE_DOWN("Down", "Normal", "res/noteDown.png"),
    NOTE_LEFT("Left", "Normal", "res/noteLeft.png"),
    NOTE_RIGHT("Right", "Normal", "res/noteRight.png"),
    HOLD_NOTE_UP("Up", "Hold", "res/holdNoteUp.png"),
    HOLD_NOTE_DOWN("Down", "Hold", "res/holdNoteDown.png"),
    HOLD_NOTE_LEFT("Left", "Hold", "res/holdNoteLeft.png"),
    HOLD_NOTE_RIGHT("Right", "Hold", "res/holdNoteRight.png"),
    NOTE_2X("Special", "DoubleScore", "res/note2x.png"),
    NOTE_BOMB("Any", "Bomb", "res/noteBomb.png"), // Special lane type
    NOTE_SPEED_UP("Special", "SpeedUp", "res/noteSpeedUp.png"),
    NOTE_SLOW_DOWN("Special", "SlowDown", "res/noteSlowDown.png");

    private static final HashMap<Map.Entry<String, String>, Image> noteSpriteMap = new HashMap<>();

    private final String laneType;
    private final String noteType;
    private final String resourcePath;

    static {
        for (NoteConfig sprite : NoteConfig.values()) {
            noteSpriteMap.put(Map.entry(sprite.laneType, sprite.noteType), new Image(sprite.resourcePath));
        }
    }

    NoteConfig(String laneType, String noteType, String resourcePath) {
        this.laneType = laneType;
        this.noteType = noteType;
        this.resourcePath = resourcePath;
    }

    /**
     * Returns a reference to the sprite image corresponding to the lane type and note type.
     * @param laneType
     * @param noteType
     * @return
     */
    public static Image getSprite(String laneType, String noteType) {
        return noteSpriteMap.get(Map.entry(laneType, noteType));
    }
}
