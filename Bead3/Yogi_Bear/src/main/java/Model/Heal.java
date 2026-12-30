package Model;

public class Heal extends Collectible {
    private static final int HEAL_SIZE = 50;

    Heal(Position position) {
        super(position, new Size(HEAL_SIZE, HEAL_SIZE));
    }
}