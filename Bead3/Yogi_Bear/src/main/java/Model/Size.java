package Model;

/**
 * Immutable 2D dimensions of a game entity in pixels.
 */
public final class Size {

    private final int width;
    private final int height;

    /**
     * Creates a size with the given width and height.
     *
     * @param width  width in pixels
     * @param height height in pixels
     */
    public Size(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width in pixels.
     *
     * @return width in pixels
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the height in pixels.
     *
     * @return height in pixels
     */
    public int getHeight() {
        return height;
    }
}