package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WallTest {

    @Test
    void getTypeReturnsConfiguredWallTypeAndSize() {
        Wall rockWall = new Wall(new Position(64, 64), Wall.WallType.ROCK);
        Wall treeWall = new Wall(new Position(128, 64), Wall.WallType.TREE);

        assertEquals(Wall.WallType.ROCK, rockWall.getType());
        assertEquals(Wall.WallType.TREE, treeWall.getType());
        assertEquals(64, rockWall.getWidth());
        assertEquals(64, rockWall.getHeight());
    }
}