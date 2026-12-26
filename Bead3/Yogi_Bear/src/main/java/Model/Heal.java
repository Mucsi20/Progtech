package Model;

public class Heal extends Sprite{
    private boolean gathered;
    public Heal(Position pos){
        super(pos, new Size(50,50));
        gathered = false;
    }
    public boolean isGathered(){return gathered;}
    public void gather(){gathered = true;}
}
