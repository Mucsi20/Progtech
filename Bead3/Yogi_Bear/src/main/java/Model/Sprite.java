package Model;

public abstract class Sprite {
    private final Position position;
    private final Size size;

    protected Sprite(Position position, Size size) {
        this.position = position;
        this.size = size;
    }

    boolean collides(Sprite other) {
        return horizontalOverlap(other) && verticalOverlap(other);
    }

    public int getX() { return position.getX(); }
    public int getY() { return position.getY(); }
    public int getWidth() { return size.getWidth(); }
    public int getHeight() { return size.getHeight(); }

    protected void moveBy(int deltaX, int deltaY) {
        position.moveBy(deltaX, deltaY);
    }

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