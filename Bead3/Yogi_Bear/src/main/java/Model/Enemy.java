package Model;

import java.util.List;

/**
 * Represents a patrolling park ranger with a forward line-of-sight detection zone.
 */
public class Enemy extends Sprite {
    private static final int SPRITE_SIZE = 64;
    private static final int DETECTION_RANGE = 64;
    private static final int BASE_SPEED = 4;

    private int horizontalDirection = 0;
    private int verticalDirection = 0;

    /**
     * Creates a park ranger at the given starting position.
     *
     * @param position top-left coordinates in pixels
     */
    Enemy(Position position) {
        super(position, new Size(SPRITE_SIZE, SPRITE_SIZE));
    }

    /**
     * Computes the ranger's forward vision area clipped against blocking walls.
     *
     * @param walls walls that may obstruct the ranger's line of sight
     * @return clipped {@link VisionArea}, which may be empty if immediately blocked
     */
    public VisionArea getVisionArea(List<Wall> walls) {
        if (horizontalDirection == 0 && verticalDirection == 0) {
            return new VisionArea(new Position(getX(), getY()), new Size(0, 0));
        }
        VisionArea rawArea = createUnclippedVisionArea();
        return clipToWalls(rawArea, walls);
    }

    /**
     * Returns the ranger's horizontal patrol direction.
     *
     * @return {@code -1} for west, {@code 1} for east, or {@code 0} if not moving horizontally
     */
    public int getHorizontalDirection() { return horizontalDirection; }

    /**
     * Returns the ranger's vertical patrol direction.
     *
     * @return {@code -1} for north, {@code 1} for south, or {@code 0} if not moving vertically
     */
    public int getVerticalDirection() { return verticalDirection; }

    /**
     * Checks whether the ranger collides with or sees Yogi within its unobstructed vision area.
     *
     * @param yogi  the player character to detect
     * @param walls walls that can block line of sight
     * @return {@code true} if Yogi is caught or spotted, {@code false} otherwise
     */
    boolean canSpot(Yogi yogi, List<Wall> walls) {
        if (collides(yogi)) {
            return true;
        }
        VisionArea visionArea = getVisionArea(walls);
        return !visionArea.isEmpty() && visionArea.collides(yogi);
    }

    /**
     * Reverses the ranger's current patrol direction.
     */
    void switchDirection() {
        horizontalDirection = -horizontalDirection;
        verticalDirection = -verticalDirection;
    }

    /**
     * Advances the ranger by one movement step along its current direction.
     */
    void move() {
        moveBy(horizontalDirection * BASE_SPEED, verticalDirection * BASE_SPEED);
    }

    /**
     * Sets the ranger's horizontal patrol direction.
     *
     * @param direction horizontal direction ({@code -1}, {@code 0}, or {@code 1})
     */
    void setHorizontalDirection(int direction) { horizontalDirection = direction; }

    /**
     * Sets the ranger's vertical patrol direction.
     *
     * @param direction vertical direction ({@code -1}, {@code 0}, or {@code 1})
     */
    void setVerticalDirection(int direction) { verticalDirection = direction; }

    private VisionArea createUnclippedVisionArea() {
        int x = getX();
        int y = getY();
        int width = getWidth();
        int height = getHeight();

        if (horizontalDirection > 0) {
            return new VisionArea(new Position(x + width, y), new Size(DETECTION_RANGE, height));
        }
        if (horizontalDirection < 0) {
            return new VisionArea(new Position(x - DETECTION_RANGE, y), new Size(DETECTION_RANGE, height));
        }
        if (verticalDirection > 0) {
            return new VisionArea(new Position(x, y + height), new Size(width, DETECTION_RANGE));
        }
        return new VisionArea(new Position(x, y - DETECTION_RANGE), new Size(width, DETECTION_RANGE));
    }

    private VisionArea clipToWalls(VisionArea rawArea, List<Wall> walls) {
        int left = rawArea.getX();
        int top = rawArea.getY();
        int right = left + rawArea.getWidth();
        int bottom = top + rawArea.getHeight();

        for (Wall wall : walls) {
            if (!rawArea.collides(wall)) {
                continue;
            }
            if (horizontalDirection > 0) {
                right = Math.min(right, wall.getX());
            } else if (horizontalDirection < 0) {
                left = Math.max(left, wall.getX() + wall.getWidth());
            } else if (verticalDirection > 0) {
                bottom = Math.min(bottom, wall.getY());
            } else if (verticalDirection < 0) {
                top = Math.max(top, wall.getY() + wall.getHeight());
            }
        }

        int clippedWidth = Math.max(0, right - left);
        int clippedHeight = Math.max(0, bottom - top);
        return new VisionArea(new Position(left, top), new Size(clippedWidth, clippedHeight));
    }
}