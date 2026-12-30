package Model;

public class Yogi extends Sprite {
    private static final int YOGI_SIZE = 50;
    private static final int BASE_SPEED = 5;
    private static final double DIAGONAL_DIVISOR = Math.sqrt(2);

    private final Position spawnPosition;

    private int horizontalSpeed = 0;
    private int verticalSpeed = 0;
    private int horizontalInput = 0;
    private int verticalInput = 0;

    Yogi(Position position) {
        super(position, new Size(YOGI_SIZE, YOGI_SIZE));
        this.spawnPosition = new Position(position.getX(), position.getY());
    }

    void setSpeed() {
        boolean movingDiagonally = horizontalInput != 0 && verticalInput != 0;
        double divisor = movingDiagonally ? DIAGONAL_DIVISOR : 1.0;
        horizontalSpeed = (int) Math.round((horizontalInput * BASE_SPEED) / divisor);
        verticalSpeed = (int) Math.round((verticalInput * BASE_SPEED) / divisor);
    }

    void moveHorizontally() {
        moveBy(horizontalSpeed, 0);
    }

    void moveVertically() {
        moveBy(0, verticalSpeed);
    }

    void respawn() {
        moveTo(spawnPosition.getX(), spawnPosition.getY());
    }

    void setInput(int horizontalInput, int verticalInput) {
        this.horizontalInput = horizontalInput;
        this.verticalInput = verticalInput;
    }

    int getHorizontalSpeed() { return horizontalSpeed; }
    int getVerticalSpeed() { return verticalSpeed; }
}