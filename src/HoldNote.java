import bagel.Image;

public class HoldNote extends Note {
    private final static int HALF_HEIGHT = 82;

    public HoldNote(NoteComponent noteComponent, String type, boolean special, String laneType, Image sprite,
                    int frame, int x, int y, int speed) {

        super(noteComponent, type, special, laneType, sprite, frame, x, y, speed);
    }

    public double getYStart() {
        return y + HALF_HEIGHT;
    }

    public double getYEnd() {
        return y - HALF_HEIGHT;
    }
}
