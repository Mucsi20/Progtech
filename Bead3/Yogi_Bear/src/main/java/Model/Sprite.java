package Model;

/**
 * Base abstraction for all positioned rectangular entities on the game board.
 */
public abstract class Sprite {
    private final Position position;
    private final Size size;

    /**
     * Creates a sprite with the given position and size.
     *
     * @param position top-left coordinates in pixels
     * @param size     width and height in pixels
     */
    protected Sprite(Position position, Size size) {
        this.position = position;
        this.size = size;
    }

    /**
     * Tests whether this sprite's bounding rectangle overlaps another sprite's bounding rectangle.
     *
     * @param other the other sprite to test against
     * @return {@code true} if the two rectangles overlap, {@code false} otherwise
     */
    boolean collides(Sprite other) {
        return horizontalOverlap(other) && verticalOverlap(other);
    }

    /**
     * Returns the x-coordinate of the sprite's top-left corner.
     *
     * @return x-coordinate in pixels
     */
    public int getX() { return position.getX(); }

    /**
     * Returns the y-coordinate of the sprite's top-left corner.
     *
     * @return y-coordinate in pixels
     */
    public int getY() { return position.getY(); }

    /**
     * Returns the width of the sprite.
     *
     * @return width in pixels
     */
    public int getWidth() { return size.getWidth(); }

    /**
     * Returns the height of the sprite.
     *
     * @return height in pixels
     */
    public int getHeight() { return size.getHeight(); }

    /**
     * Translates this sprite by the given horizontal and vertical offsets.
     *
     * @param deltaX horizontal offset in pixels
     * @param deltaY vertical offset in pixels
     */
    protected void moveBy(int deltaX, int deltaY) {
        position.moveBy(deltaX, deltaY);
    }

    /**
     * Moves this sprite directly to the specified pixel coordinates.
     *
     * @param x target x-coordinate in pixels
     * @param y target y-coordinate in pixels
     */
    protected void moveTo(int x, int y) {
        position.moveTo(x, y);
    }

    private boolean horizontalOverlap(Sprite other) {
        int left = getX();
        int right = left + getWidth();
        int otherLeft = other.getX();
        int otherRight = otherLeft + other.getWidth();
        return left < otherRight && right > otherLeft;
    }

    private boolean verticalOverlap(Sprite other) {
        int top = getY();
        int bottom = top + getHeight();
        int otherTop = other.getY();
        int otherBottom = otherTop + other.getHeight();
        return top < otherBottom && bottom > otherTop;
    }
}