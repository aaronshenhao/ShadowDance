import bagel.Image;

import java.util.LinkedList;

public class Lane extends Entity {
    private final String type;

    private final LinkedList<Note> notes = new LinkedList<>();

    public Lane(String type, Image sprite, double x, double y) {
        this.type = type;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    @Override
    public void update() {
        for (Note note : notes) {
            note.update();
            // TODO: Check out of bounds
        }
    }

    @Override
    public void render() {
        super.render();
        for (Note note : notes) {
            note.render();
        }
    }

    public void addNote(Note note) {
        notes.add(note);
    }

    public String getType() {
        return type;
    }
}
