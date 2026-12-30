package Model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads a level grid from classpath resources and initializes all map entities and ranger patrol axes.
 */
final class Level {
    private static final String LEVEL_PATH_PREFIX = "/levels/level";
    private static final int GRID_ROWS = 16;
    private static final int GRID_COLUMNS = 30;
    private static final int GRID_SIZE = 64;

    private final List<Enemy> enemies = new ArrayList<>();
    private final List<Wall> walls = new ArrayList<>();
    private final List<Coin> coins = new ArrayList<>();
    private final List<Heal> heals = new ArrayList<>();
    private final char[][] entities = new char[GRID_ROWS][GRID_COLUMNS];
    private final int levelIndex;

    private Yogi yogi;

    /**
     * Loads and initializes the level corresponding to the given zero-based index.
     *
     * @param levelIndex zero-based level index
     */
    Level(int levelIndex) {
        this.levelIndex = levelIndex;
        buildLevel();
        assignEnemyDirections();
    }

    /**
     * Checks whether all picnic baskets on this level have been collected.
     *
     * @return {@code true} if every basket is gathered, {@code false} otherwise
     */
    boolean isCleared() {
        for (Coin coin : coins) {
            if (!coin.isGathered()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns Yogi's instance for this level.
     *
     * @return {@link Yogi} instance
     */
    Yogi getYogi() { return yogi; }

    /**
     * Returns the list of rangers on this level.
     *
     * @return list of {@link Enemy} objects
     */
    List<Enemy> getEnemies() { return enemies; }

    /**
     * Returns the list of picnic baskets on this level.
     *
     * @return list of {@link Coin} objects
     */
    List<Coin> getCoins() { return coins; }

    /**
     * Returns the list of walls on this level.
     *
     * @return list of {@link Wall} objects
     */
    List<Wall> getWalls() { return walls; }

    /**
     * Returns the list of heart pickups on this level.
     *
     * @return list of {@link Heal} objects
     */
    List<Heal> getHeals() { return heals; }

    private void buildLevel() {
        String resourcePath = LEVEL_PATH_PREFIX + (levelIndex + 1) + ".txt";
        InputStream inputStream = getClass().getResourceAsStream(resourcePath);

        if (inputStream == null) {
            throw new IllegalStateException("Level file not found on classpath: " + resourcePath);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            int row = 0;
            while ((line = reader.readLine()) != null && row < GRID_ROWS) {
                parseRow(line, row);
                row++;
            }
        } catch (IOException exception) {
            throw new RuntimeException("Failed to read level: " + resourcePath, exception);
        }

        if (yogi == null) {
            throw new IllegalStateException("Level file is missing Yogi spawn ('Y'): " + resourcePath);
        }
    }

    private void parseRow(String line, int row) {
        int columnLimit = Math.min(line.length(), GRID_COLUMNS);
        for (int column = 0; column < columnLimit; column++) {
            char tile = line.charAt(column);
            entities[row][column] = tile;
            createEntity(tile, new Position(column * GRID_SIZE, row * GRID_SIZE));
        }
    }

    private void createEntity(char tile, Position position) {
        switch (tile) {
            case 'T' -> walls.add(new Wall(position, Wall.WallType.TREE));
            case 'R' -> walls.add(new Wall(position, Wall.WallType.ROCK));
            case 'Y' -> yogi = new Yogi(position);
            case 'C' -> coins.add(new Coin(position));
            case 'E' -> enemies.add(new Enemy(position));
            case 'H' -> heals.add(new Heal(position));
            default -> { }
        }
    }

    private void assignEnemyDirections() {
        for (Enemy enemy : enemies) {
            assignLongestDirection(enemy);
        }
    }

    private void assignLongestDirection(Enemy enemy) {
        int startColumn = enemy.getX() / GRID_SIZE;
        int startRow = enemy.getY() / GRID_SIZE;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        int bestHorizontal = 1;
        int bestVertical = 0;
        int maxFreeTiles = -1;

        for (int[] direction : directions) {
            int freeTiles = countFreeTiles(startColumn, startRow, direction[0], direction[1]);
            if (freeTiles > maxFreeTiles) {
                maxFreeTiles = freeTiles;
                bestHorizontal = direction[0];
                bestVertical = direction[1];
            }
        }

        enemy.setHorizontalDirection(bestHorizontal);
        enemy.setVerticalDirection(bestVertical);
    }

    private int countFreeTiles(int startColumn, int startRow, int columnStep, int rowStep) {
        int freeTiles = 0;
        int column = startColumn;
        int row = startRow;

        while (isInsideGrid(column, row) && !isWallTile(entities[row][column])) {
            freeTiles++;
            column += columnStep;
            row += rowStep;
        }
        return freeTiles;
    }

    private boolean isInsideGrid(int column, int row) {
        return row >= 0 && row < GRID_ROWS && column >= 0 && column < GRID_COLUMNS;
    }

    private boolean isWallTile(char tile) {
        return tile == 'R' || tile == 'T';
    }
}