package Model;

public class Wall extends Sprite {
    public enum WallType { TREE, ROCK }

    private static final int WALL_SIZE = 64;

    private final WallType type;

    Wall(Position position, WallType type) {
        super(position, new Size(WALL_SIZE, WALL_SIZE));
        this.type = type;
    }

    public WallType getType() {
        return type;
    }
}