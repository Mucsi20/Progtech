package Model;

public abstract class Collectible extends Sprite {
    private boolean gathered = false;

    protected Collectible(Position position, Size size) {
        super(position, size);
    }

    public boolean isGathered() {
        return gathered;
    }

    void gather() {
        gathered = true;
    }
}