package ShadowDance.config;

import bagel.Image;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * This enum groups each note's sprite with their associated lanes and note types, and contains a method for finding
 * the correct sprite, given a note's designated lane and type. Also contains a list of special notes for checking if
 * a note is special.
 * Lane and note names are expected to be capitalized.
 * A note with "Any" as its land type means that its note type uses the same sprite no matter which lane it appears in.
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
    private static final HashSet<String> multilaneNoteTypes = new HashSet<>();
    private static final HashSet<String> specialNoteTypes = new HashSet<>();

    private final String laneType;
    private final String noteType;
    private final String resourcePath;

    // Static constructor for keeping track of special note types
    static {
        for (NoteConfig sprite : NoteConfig.values()) {
            // Check if it should be stored in the tracked note types
            if (sprite.laneType.equals("Any")) {
                multilaneNoteTypes.add(sprite.noteType);
            }
            if (!sprite.noteType.equals("Normal") && !sprite.noteType.equals("Hold")) {
                specialNoteTypes.add(sprite.noteType);
            }

            // Add an entry to the sprite map
            noteSpriteMap.put(Map.entry(sprite.laneType, sprite.noteType), new Image(sprite.resourcePath));
        }
    }

    NoteConfig(String laneType, String noteType, String resourcePath) {
        this.laneType = laneType;
        this.noteType = noteType;
        this.resourcePath = resourcePath;
    }

    /**
     * Given a note's designated lane and its type, returns the appropriate sprite to use.
     *
     * @param laneType the lane type.
     * @param noteType the note type.
     * @return a reference to the sprite object.
     */
    public static Image getSprite(String laneType, String noteType) {
        // Check if it needs to be referenced with an "Any" lane type
        if (multilaneNoteTypes.contains(noteType)) {
            return noteSpriteMap.get(Map.entry("Any", noteType));
        }

        // Retrieve sprite from sprite map
        return noteSpriteMap.get(Map.entry(laneType, noteType));
    }

    /**
     * Checks if a note
     * @param noteType
     * @return
     */
    public static boolean isSpecial(String noteType) {
        return specialNoteTypes.contains(noteType);
    }
}
