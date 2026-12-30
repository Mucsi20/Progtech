package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PositionTest {

    @Test
    void constructorSetsInitialCoordinates() {
        Position position = new Position(10, 25);

        assertEquals(10, position.getX());
        assertEquals(25, position.getY());
    }

    @Test
    void moveByOffsetsCoordinates() {
        Position position = new Position(10, 20);

        position.moveBy(5, -8);

        assertEquals(15, position.getX());
        assertEquals(12, position.getY());
    }

    @Test
    void moveToReplacesCoordinates() {
        Position position = new Position(10, 20);

        position.moveTo(100, 200);

        assertEquals(100, position.getX());
        assertEquals(200, position.getY());
    }
}