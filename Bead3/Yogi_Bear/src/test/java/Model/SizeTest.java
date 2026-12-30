package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SizeTest {

    @Test
    void gettersReturnDimensions() {
        Size size = new Size(64, 50);

        assertEquals(64, size.getWidth());
        assertEquals(50, size.getHeight());
    }
}