package Model;

public class Sprite {

    private final Position position;
    private final Size size;

    Sprite(Position position, Size size) {
        this.position = position;
        this.size = size;
    }

    boolean collides(Sprite other) {
        boolean overlapsHorizontally = horizontalOverlap(other);
        boolean overlapsVertically = verticalOverlap(other);
        return overlapsHorizontally && overlapsVertically;
    }

    public int getX() {
        return position.getX();
    }

    public int getY() {
        return position.getY();
    }

    public int getWidth() {
        return size.getWidth();
    }

    public int getHeight() {
        return size.getHeight();
    }

    protected void moveBy(int dx, int dy) {
        position.moveBy(dx, dy);
    }

    protected void moveTo(int x, int y){
        position.moveTo(x,y);
    }

    private boolean horizontalOverlap(Sprite other) {
        int left = getX();
        int right = left + getWidth();
        int otherLeft = other.getX();
        int otherRight = otherLeft + other.getWidth();
        boolean startsBeforeOtherEnds = left < otherRight;
        boolean endsAfterOtherStarts = right > otherLeft;
        return startsBeforeOtherEnds && endsAfterOtherStarts;
    }

    private boolean verticalOverlap(Sprite other) {
        int top = getY();
        int bottom = top + getHeight();
        int otherTop = other.getY();
        int otherBottom = otherTop + other.getHeight();
        boolean startsBeforeOtherEnds = top < otherBottom;
        boolean endsAfterOtherStarts = bottom > otherTop;
        return startsBeforeOtherEnds && endsAfterOtherStarts;
    }
}
