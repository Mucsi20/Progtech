package arkanoid.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

final class Level {

    // One file cell is one brick. 40px keeps 20 bricks inside an 800px board.
    private static final int BRICK_WIDTH = 40;
    private static final int BRICK_HEIGHT = 20;

    private final List<Brick> bricks = new ArrayList<>();

    Level(String levelPath) throws IOException {
        load(levelPath);
    }

    boolean removeCollidingBrick(Ball ball) {
        Optional<Brick> hit = collidingBrick(ball);
        if (!hit.isPresent()) {
            return false;
        }
        Brick hitBrick = hit.get();
        hitBrick.hit();
        if (hitBrick.getType() <= 0){
            bricks.remove(hitBrick);
        }
        return true;
    }

    boolean isCleared() {
        return bricks.isEmpty();
    }

    List<Brick> getBricks() {
        return Collections.unmodifiableList(bricks);
    }

    private void load(String levelPath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(levelPath))) {
            readRows(reader);
        }
    }

    private void readRows(BufferedReader reader) throws IOException {
        String line;
        int row = 0;
        while ((line = reader.readLine()) != null) {
            addBricksInRow(line, row);
            row++;
        }
    }

    private void addBricksInRow(String line, int row) {
        for (int column = 0; column < line.length(); column++) {
            addBrickIfPresent(line.charAt(column), column, row);
        }
    }

    private void addBrickIfPresent(char cell, int column, int row) {
        if (!isBrickType(cell)) {
            return;
        }
        bricks.add(brickAt(cell, column, row));
    }

    private Brick brickAt(char cell, int column, int row) {
        Position position = new Position(column * BRICK_WIDTH, row * BRICK_HEIGHT);
        Size size = new Size(BRICK_WIDTH, BRICK_HEIGHT);
        int type = Character.digit(cell, 10);
        return new Brick(position, size, type);
    }

    private Optional<Brick> collidingBrick(Ball ball) {
        for (Brick brick : bricks) {
            if (ball.collides(brick)) {
                return Optional.of(brick);
            }
        }
        return Optional.empty();
    }

    private boolean isBrickType(char cell) {
        return cell >= '0' && cell <= '9';
    }
}
