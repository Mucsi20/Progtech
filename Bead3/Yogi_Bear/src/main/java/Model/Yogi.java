package Model;

/**
 * Represents the player-controlled Yogi Bear character, handling movement speed normalization
 * and respawn positioning.
 */
public class Yogi extends Sprite {
    private static final int YOGI_SIZE = 50;
    private static final int BASE_SPEED = 5;
    private static final double DIAGONAL_DIVISOR = Math.sqrt(2);

    private final Position spawnPosition;

    private int horizontalSpeed = 0;
    private int verticalSpeed = 0;
    private int horizontalInput = 0;
    private int verticalInput = 0;

    /**
     * Creates Yogi at the given spawn position.
     *
     * @param position initial spawn coordinates in pixels
     */
    Yogi(Position position) {
        super(position, new Size(YOGI_SIZE, YOGI_SIZE));
        this.spawnPosition = new Position(position.getX(), position.getY());
    }

    /**
     * Computes axis movement speeds from current input, normalizing diagonal movement.
     */
    void setSpeed() {
        boolean movingDiagonally = horizontalInput != 0 && verticalInput != 0;
        double divisor = movingDiagonally ? DIAGONAL_DIVISOR : 1.0;
        horizontalSpeed = (int) Math.round((horizontalInput * BASE_SPEED) / divisor);
        verticalSpeed = (int) Math.round((verticalInput * BASE_SPEED) / divisor);
    }

    /**
     * Moves Yogi along the horizontal axis by the current horizontal speed.
     */
    void moveHorizontally() {
        moveBy(horizontalSpeed, 0);
    }

    /**
     * Moves Yogi along the vertical axis by the current vertical speed.
     */
    void moveVertically() {
        moveBy(0, verticalSpeed);
    }

    /**
     * Returns Yogi to the initial level spawn position.
     */
    void respawn() {
        moveTo(spawnPosition.getX(), spawnPosition.getY());
    }

    /**
     * Sets Yogi's directional movement input.
     *
     * @param horizontalInput horizontal input axis ({@code -1}, {@code 0}, or {@code 1})
     * @param verticalInput   vertical input axis ({@code -1}, {@code 0}, or {@code 1})
     */
    void setInput(int horizontalInput, int verticalInput) {
        this.horizontalInput = horizontalInput;
        this.verticalInput = verticalInput;
    }

    /**
     * Returns Yogi's current horizontal speed in pixels per frame.
     *
     * @return horizontal speed
     */
    int getHorizontalSpeed() { return horizontalSpeed; }

    /**
     * Returns Yogi's current vertical speed in pixels per frame.
     *
     * @return vertical speed
     */
    int getVerticalSpeed() { return verticalSpeed; }
}