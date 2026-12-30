package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class YogiTest {

    @Test
    void horizontalMovementMovesYogiByBaseSpeed() {
        Yogi yogi = new Yogi(new Position(100, 100));
        yogi.setInput(1, 0);

        yogi.setSpeed();
        yogi.moveHorizontally();
        yogi.moveVertically();

        assertEquals(105, yogi.getX());
        assertEquals(100, yogi.getY());
    }

    @Test
    void diagonalMovementScalesSpeedBySquareRootOfTwo() {
        Yogi yogi = new Yogi(new Position(100, 100));
        yogi.setInput(1, 1);

        yogi.setSpeed();
        yogi.moveHorizontally();
        yogi.moveVertically();

        assertEquals(104, yogi.getX());
        assertEquals(104, yogi.getY());
    }

    @Test
    void respawnReturnsYogiToInitialSpawnPosition() {
        Yogi yogi = new Yogi(new Position(64, 128));
        yogi.setInput(1, 0);
        yogi.setSpeed();
        yogi.moveHorizontally();

        yogi.respawn();

        assertEquals(64, yogi.getX());
        assertEquals(128, yogi.getY());
    }
}