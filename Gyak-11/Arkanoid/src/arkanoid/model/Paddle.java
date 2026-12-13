package arkanoid.model;

public final class Paddle extends Sprite {

    private int velocityX;

    Paddle(Position position, Size size) {
        super(position, size);
    }

    void move(int boardWidth) {
        if (canMove(boardWidth)) {
            moveBy(velocityX, 0);
        }
    }

    void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }

    private boolean canMove(int boardWidth) {
        boolean movingLeftInsideBoard = velocityX < 0 && getX() > 0;
        boolean movingRightInsideBoard = velocityX > 0 && getX() + getWidth() <= boardWidth;
        return movingLeftInsideBoard || movingRightInsideBoard;
    }
}
