package arkanoid.model;

public final class Ball extends Sprite {

    private static final int INITIAL_SPEED = 29;

    private int velocityX = INITIAL_SPEED;
    private int velocityY = INITIAL_SPEED;

    Ball(Position position, Size size) {
        super(position, size);
    }

    void moveHorizontally() {
        moveBy(velocityX, 0);
    }

    void moveVertically() {
        moveBy(0, velocityY);
    }

    boolean hitsSideWall(int boardWidth) {
        boolean hitsLeftWall = getX() <= 0;
        boolean hitsRightWall = getX() + getWidth() >= boardWidth;
        return hitsLeftWall || hitsRightWall;
    }

    boolean hitsTopWall() {
        return getY() <= 0;
    }

    boolean isBelow(int boardHeight) {
        return getY() >= boardHeight;
    }

    void reverseHorizontalVelocity() {
        velocityX = -velocityX;
    }

    void reverseVerticalVelocity() {
        velocityY = -velocityY;
    }

}
