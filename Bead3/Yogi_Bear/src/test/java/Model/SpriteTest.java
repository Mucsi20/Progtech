package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpriteTest {

    private static class DummySprite extends Sprite {
        DummySprite(int x, int y, int width, int height) {
            super(new Position(x, y), new Size(width, height));
        }
    }

    @Test
    void gettersReturnPositionAndSize() {
        Sprite sprite = new DummySprite(12, 34, 50, 64);

        assertEquals(12, sprite.getX());
        assertEquals(34, sprite.getY());
        assertEquals(50, sprite.getWidth());
        assertEquals(64, sprite.getHeight());
    }

    @Test
    void collidesReturnsTrueWhenRectanglesOverlap() {
        Sprite first = new DummySprite(0, 0, 50, 50);
        Sprite second = new DummySprite(40, 40, 50, 50);

        boolean result = first.collides(second);

        assertTrue(result);
    }

    @Test
    void collidesReturnsFalseWhenOnlyTouchingEdges() {
        Sprite first = new DummySprite(0, 0, 50, 50);
        Sprite second = new DummySprite(50, 0, 50, 50);

        boolean result = first.collides(second);

        assertFalse(result);
    }
}