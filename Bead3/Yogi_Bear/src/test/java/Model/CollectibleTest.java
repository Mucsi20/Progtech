package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectibleTest {

    @Test
    void coinStartsUngatheredWithExpectedSize() {
        Coin coin = new Coin(new Position(64, 128));

        assertFalse(coin.isGathered());
        assertEquals(64, coin.getX());
        assertEquals(128, coin.getY());
        assertEquals(64, coin.getWidth());
        assertEquals(64, coin.getHeight());
    }

    @Test
    void healStartsUngatheredWithExpectedSize() {
        Heal heal = new Heal(new Position(128, 64));

        assertFalse(heal.isGathered());
        assertEquals(50, heal.getWidth());
        assertEquals(50, heal.getHeight());
    }

    @Test
    void gatherMarksCollectibleAsGathered() {
        Coin coin = new Coin(new Position(0, 0));

        coin.gather();

        assertTrue(coin.isGathered());
    }
}