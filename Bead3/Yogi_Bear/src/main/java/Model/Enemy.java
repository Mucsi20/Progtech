package Model;

import java.util.List;

public class Enemy extends Sprite {
    private static final int SPRITE_SIZE = 64;
    private static final int DETECTION_RANGE = 64; // >= Yogi width (50 px)
    private static final int BASE_SPEED = 4;

    private int horizontalDirection = 0;
    private int verticalDirection = 0;

    Enemy(Position position) {
        super(position, new Size(SPRITE_SIZE, SPRITE_SIZE));
    }

    public VisionArea getVisionArea(List<Wall> walls) {
        if (horizontalDirection == 0 && verticalDirection == 0) {
            return new VisionArea(new Position(getX(), getY()), new Size(0, 0));
        }
        VisionArea rawArea = createUnclippedVisionArea();
        return clipToWalls(rawArea, walls);
    }

    public int getHorizontalDirection() { return horizontalDirection; }
    public int getVerticalDirection() { return verticalDirection; }

    boolean canSpot(Yogi yogi, List<Wall> walls) {
        if (collides(yogi)) {
            return true;
        }
        VisionArea visionArea = getVisionArea(walls);
        return !visionArea.isEmpty() && visionArea.collides(yogi);
    }

    void switchDirection() {
        horizontalDirection = -horizontalDirection;
        verticalDirection = -verticalDirection;
    }

    void move() {
        moveBy(horizontalDirection * BASE_SPEED, verticalDirection * BASE_SPEED);
    }

    void setHorizontalDirection(int direction) { horizontalDirection = direction; }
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