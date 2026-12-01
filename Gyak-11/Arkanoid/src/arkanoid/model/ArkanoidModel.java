package arkanoid.model;

import java.io.IOException;
import java.util.List;

public final class ArkanoidModel {

    private static final int PADDLE_WIDTH = 800;
    private static final int PADDLE_HEIGHT = 20;
    private static final int PADDLE_BOTTOM_MARGIN = 30;
    private static final int PADDLE_SPEED = 2;
    private static final int BALL_SIZE = 20;
    private static final int LEVEL_COUNT = 3;
    private static final String LEVEL_PATH_PREFIX = "data/levels/level0";

    private final int boardWidth;
    private final int boardHeight;
    private boolean paused;
    private int levelIndex;
    private Level level;
    private Ball ball;
    private Ball[] balls;
    private Paddle paddle;

    public ArkanoidModel(Size boardSize) {
        boardWidth = boardSize.getWidth();
        boardHeight = boardSize.getHeight();
        startLevel(0);
    }

    public void advanceFrame() {
        if (!paused) {
            moveBall();
            paddle.move(boardWidth);
        }
        if (level.isCleared()) {
            startLevel(nextLevelIndex());
        }
    }

    public void movePaddleLeft() {
        paddle.setVelocityX(-PADDLE_SPEED);
    }

    public void movePaddleRight() {
        paddle.setVelocityX(PADDLE_SPEED);
    }

    public void stopPaddle() {
        paddle.setVelocityX(0);
    }

    public void togglePaused() {
        paused = !paused;
    }

    public int getBoardWidth() {
        return boardWidth;
    }

    public int getBoardHeight() {
        return boardHeight;
    }

    public Ball getBall() {
        return ball;
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public List<Brick> getBricks() {
        return level.getBricks();
    }

    private void moveBall() {
        moveBallHorizontally();
        moveBallVertically();
    }

    private void moveBallHorizontally() {
        ball.moveHorizontally();
        bounceOffSideWall();
        bounceOffBrickHorizontally();
    }

    private void bounceOffSideWall() {
        if (ball.hitsSideWall(boardWidth)) {
            ball.reverseHorizontalVelocity();
        }
    }



    private void bounceOffBrickHorizontally() {
        if (level.removeCollidingBrick(ball)) {
            ball.reverseHorizontalVelocity();
        }
    }

    private void moveBallVertically() {
        ball.moveVertically();
        bounceOffTopWall();
        reloadIfBallLost();
        bounceOffBrickVertically();
        bounceOffPaddle();
    }

    private void bounceOffTopWall() {
        if (ball.hitsTopWall()) {
            ball.reverseVerticalVelocity();
        }
    }

    private void reloadIfBallLost() {
        // Reloading replaces the ball, so the hit checks below apply to the new one.
        if (ball.isBelow(boardHeight)) {
            startLevel(0);
        }
    }

    private void bounceOffBrickVertically() {
        if (level.removeCollidingBrick(ball)) {
            ball.reverseVerticalVelocity();
        }
    }

    private void bounceOffPaddle() {
        if (paddle.collides(ball)) {
            ball.reverseVerticalVelocity();
        }
    }

    private int nextLevelIndex() {
        return (levelIndex + 1) % LEVEL_COUNT;
    }

    private void startLevel(int newLevelIndex) {
        levelIndex = newLevelIndex;
        level = loadLevel(newLevelIndex);
        paddle = new Paddle(paddleStart(), paddleSize());
        ball = new Ball(ballStart(), ballSize());
    }

    private Level loadLevel(int index) {
        String path = LEVEL_PATH_PREFIX + index + ".txt";
        try {
            return new Level(path);
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read level " + path, ex);
        }
    }

    private Position paddleStart() {
        int x = (boardWidth - PADDLE_WIDTH) / 2;
        int y = boardHeight - PADDLE_BOTTOM_MARGIN - PADDLE_HEIGHT;
        return new Position(x, y);
    }

    private Size paddleSize() {
        return new Size(PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private Position ballStart() {
        return new Position(boardWidth / 2, boardHeight / 2);
    }

    private Size ballSize() {
        return new Size(BALL_SIZE, BALL_SIZE);
    }
}
