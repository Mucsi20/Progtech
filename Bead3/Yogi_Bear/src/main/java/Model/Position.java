package Model;

/**
 * Mutable 2D coordinate representing a sprite's top-left pixel position.
 */
public final class Position {
    private int x;
    private int y;

    /**
     * Creates a position with the given coordinates.
     *
     * @param x horizontal pixel coordinate
     * @param y vertical pixel coordinate
     */
    Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the horizontal pixel coordinate.
     *
     * @return x-coordinate in pixels
     */
    public int getX() { return x; }

    /**
     * Returns the vertical pixel coordinate.
     *
     * @return y-coordinate in pixels
     */
    public int getY() { return y; }

    /**
     * Offsets the current coordinates by the specified deltas.
     *
     * @param deltaX horizontal offset in pixels
     * @param deltaY vertical offset in pixels
     */
    void moveBy(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    /**
     * Sets the coordinates directly to a new location.
     *
     * @param newX target x-coordinate in pixels
     * @param newY target y-coordinate in pixels
     */
    void moveTo(int newX, int newY) {
        x = newX;
        y = newY;
    }
}