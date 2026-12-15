package Model;

public class Wall extends Sprite{
    public enum WallType{tree, rock};
    public WallType type;
    public Wall(Position pos, Size size, WallType type){
        super(pos, size);
        this.type = type;
    }
}
