package Model;

public final class VisionArea extends Sprite {
    VisionArea(Position position, Size size) {
        super(position, size);
    }

    public boolean isEmpty() {
        return getWidth() <= 0 || getHeight() <= 0;
    }
}