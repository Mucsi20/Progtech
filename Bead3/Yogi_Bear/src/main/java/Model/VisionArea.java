package Model;

/**
 * Rectangular region representing a park ranger's active forward line-of-sight zone.
 */
public final class VisionArea extends Sprite {

    /**
     * Creates a vision area with the specified bounds.
     *
     * @param position top-left coordinates in pixels
     * @param size     width and height in pixels
     */
    VisionArea(Position position, Size size) {
        super(position, size);
    }

    /**
     * Checks whether the vision area has zero width or height.
     *
     * @return {@code true} if the area is empty, {@code false} otherwise
     */
    public boolean isEmpty() {
        return getWidth() <= 0 || getHeight() <= 0;
    }
}