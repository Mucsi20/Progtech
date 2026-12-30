package Model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EnemyTest {

    @Test
    void moveAndSwitchDirectionUpdatePositionAndDirection() {
        Enemy enemy = new Enemy(new Position(100, 100));
        enemy.setHorizontalDirection(1);

        enemy.move();
        enemy.switchDirection();

        assertEquals(104, enemy.getX());
        assertEquals(100, enemy.getY());
        assertEquals(-1, enemy.getHorizontalDirection());
        assertEquals(0, enemy.getVerticalDirection());
    }

    @Test
    void getVisionAreaProjectsOneTileForwardWhenUnobstructed() {
        Enemy enemy = new Enemy(new Position(64, 64));
        enemy.setHorizontalDirection(1);

        VisionArea vision = enemy.getVisionArea(List.of());

        assertFalse(vision.isEmpty());
        assertEquals(128, vision.getX());
        assertEquals(64, vision.getY());
        assertEquals(64, vision.getWidth());
        assertEquals(64, vision.getHeight());
    }

    @Test
    void getVisionAreaClipsAtBlockingWall() {
        Enemy enemy = new Enemy(new Position(64, 64));
        enemy.setHorizontalDirection(1);
        Wall blockingWall = new Wall(new Position(160, 64), Wall.WallType.ROCK);

        VisionArea vision = enemy.getVisionArea(List.of(blockingWall));

        assertEquals(128, vision.getX());
        assertEquals(32, vision.getWidth());
    }

    @Test
    void canSpotReturnsTrueWhenYogiIsInVisionRange() {
        Enemy enemy = new Enemy(new Position(64, 64));
        enemy.setHorizontalDirection(1);
        Yogi yogi = new Yogi(new Position(140, 70));

        boolean spotted = enemy.canSpot(yogi, List.of());

        assertTrue(spotted);
    }

    @Test
    void canSpotReturnsFalseWhenWallBlocksVision() {
        Enemy enemy = new Enemy(new Position(64, 64));
        enemy.setHorizontalDirection(1);
        Wall blockingWall = new Wall(new Position(128, 64), Wall.WallType.TREE);
        Yogi yogi = new Yogi(new Position(140, 70));

        boolean spotted = enemy.canSpot(yogi, List.of(blockingWall));

        assertFalse(spotted);
    }
}