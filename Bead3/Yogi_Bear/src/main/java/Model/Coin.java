package Model;

public class Coin extends Collectible {
    private static final int COIN_SIZE = 64;

    Coin(Position position) {
        super(position, new Size(COIN_SIZE, COIN_SIZE));
    }
}