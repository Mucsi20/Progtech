package Model;

public class Wall extends Sprite{
    public enum WallType{tree, rock};
    public WallType type;
    public Wall(Position pos, WallType type){
        super(pos, new Size(64,64));
        this.type = type;
    }
}
