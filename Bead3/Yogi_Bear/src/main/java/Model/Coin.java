package Model;

/**
 * Represents a picnic basket that must be collected to complete a level.
 */
public class Coin extends Collectible {
    private static final int COIN_SIZE = 64;

    /**
     * Creates a picnic basket at the given position.
     *
     * @param position top-left coordinates of the basket in pixels
     */
    Coin(Position position) {
        super(position, new Size(COIN_SIZE, COIN_SIZE));
    }
}