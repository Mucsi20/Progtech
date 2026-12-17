package Model;

public class Coin extends Sprite{
    private boolean gathered;
    public Coin(Position pos){
        super(pos, new Size(50,50));
        gathered = false;
    }
    public boolean isGathered(){return gathered;}
    public void gather(){gathered = true;}
}
