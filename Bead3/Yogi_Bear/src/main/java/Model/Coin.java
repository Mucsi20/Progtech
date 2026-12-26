package Model;

public class Coin extends Sprite{
    private boolean gathered;
    public Coin(Position pos){
        super(pos, new Size(64,64));
        gathered = false;
    }
    public boolean isGathered(){return gathered;}
    public void gather(){gathered = true;}
}
