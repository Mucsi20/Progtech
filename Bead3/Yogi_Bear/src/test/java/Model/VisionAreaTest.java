package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VisionAreaTest {

    @Test
    void isEmptyReturnsTrueWhenWidthOrHeightIsZero() {
        VisionArea zeroWidth = new VisionArea(new Position(0, 0), new Size(0, 64));
        VisionArea zeroHeight = new VisionArea(new Position(0, 0), new Size(64, 0));

        assertTrue(zeroWidth.isEmpty());
        assertTrue(zeroHeight.isEmpty());
    }

    @Test
    void isEmptyReturnsFalseWhenBothDimensionsArePositive() {
        VisionArea area = new VisionArea(new Position(64, 64), new Size(64, 64));

        boolean empty = area.isEmpty();

        assertFalse(empty);
    }
}