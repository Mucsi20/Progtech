package Model;

/**
 * Represents a heart pickup that restores one health point when collected.
 */
public class Heal extends Collectible {
    private static final int HEAL_SIZE = 50;

    /**
     * Creates a heart pickup at the given position.
     *
     * @param position top-left coordinates in pixels
     */
    Heal(Position position) {
        super(position, new Size(HEAL_SIZE, HEAL_SIZE));
    }
}