package Model;

/**
 * Represents an impassable obstacle (tree or rock) on the game map.
 */
public class Wall extends Sprite {

    /**
     * Visual category of an obstacle tile.
     */
    public enum WallType {
        /** Tree obstacle. */
        TREE,
        /** Rock obstacle. */
        ROCK
    }

    private static final int WALL_SIZE = 64;

    private final WallType type;

    /**
     * Creates a wall tile of the given type at the specified position.
     *
     * @param position top-left coordinates in pixels
     * @param type     obstacle category
     */
    Wall(Position position, WallType type) {
        super(position, new Size(WALL_SIZE, WALL_SIZE));
        this.type = type;
    }

    /**
     * Returns the obstacle category of this wall.
     *
     * @return {@link WallType} of this wall
     */
    public WallType getType() {
        return type;
    }
}