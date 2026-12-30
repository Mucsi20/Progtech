package Model;

import java.util.Collections;
import java.util.List;

/**
 * Core game state and simulation logic for Yogi Bear.
 * Manages level loading, entity movement, collision and ranger detection, timer tracking, and score saving.
 */
public class GameModel {
    private static final int MAX_HEALTH_POINTS = 3;
    private static final int TOTAL_LEVELS = 16;
    private static final long NANOSECONDS_PER_SECOND = 1_000_000_000L;
    private static final long SECONDS_PER_MINUTE = 60L;

    private final Database database;

    private Level level;
    private Yogi yogi;
    private List<Enemy> enemies;
    private List<Coin> coins;
    private List<Wall> walls;
    private List<Heal> heals;

    private int collectedCoins = 0;
    private int levelIndex;
    private int healthPoints;
    private String playerName = "";

    private long elapsedNanos = 0;
    private long lastTimeNanos;

    private boolean paused = false;
    private boolean lost = false;
    private boolean won = false;
    private boolean scoreSaved = false;

    /**
     * Creates a new game session starting at the specified level using the default database.
     *
     * @param levelIndex zero-based index of the starting level
     */
    public GameModel(int levelIndex) {
        this(levelIndex, new Database());
    }

    /**
     * Creates a new game session with an injected database instance.
     *
     * @param levelIndex zero-based index of the starting level
     * @param database   database handler used for score persistence
     */
    GameModel(int levelIndex, Database database) {
        this.database = database;
        this.healthPoints = MAX_HEALTH_POINTS;
        resetTimer();
        loadLevel(levelIndex);
    }

    /**
     * Advances the game simulation by one frame when the game is active and not paused.
     */
    public void advanceFrame() {
        if (won || lost) {
            return;
        }

        updateTimer();
        if (paused) {
            return;
        }

        moveEnemies();
        handleEnemyWallCollisions();
        handleYogiDetection();
        if (lost) {
            return;
        }

        handleYogiPickups();
        moveYogi();
        checkLevelCompletion();
    }

    /**
     * Persists the player's score once to the database if a non-blank name is provided.
     *
     * @param playerName name entered by the player
     */
    public void saveScore(String playerName) {
        if (scoreSaved || playerName == null || playerName.isBlank()) {
            return;
        }
        this.playerName = playerName.trim();
        this.scoreSaved = true;
        database.insert(this.playerName, collectedCoins, levelIndex + 1, getFormattedTime(), won);
    }

    /**
     * Updates Yogi's current directional input.
     *
     * @param horizontalInput horizontal input axis ({@code -1}, {@code 0}, or {@code 1})
     * @param verticalInput   vertical input axis ({@code -1}, {@code 0}, or {@code 1})
     */
    public void setYogiInput(int horizontalInput, int verticalInput) {
        yogi.setInput(horizontalInput, verticalInput);
    }

    /**
     * Toggles the paused state and synchronizes the elapsed timer.
     */
    public void togglePaused() {
        updateTimer();
        paused = !paused;
    }

    /**
     * Returns a snapshot of the current game statistics.
     *
     * @return {@link Score} summary for the current session
     */
    public Score getScore() {
        return new Score(collectedCoins, getFormattedTime(), playerName, levelIndex + 1);
    }

    /**
     * Formats the elapsed gameplay duration as {@code mm:ss}.
     *
     * @return formatted elapsed time string
     */
    public String getFormattedTime() {
        long totalSeconds = elapsedNanos / NANOSECONDS_PER_SECOND;
        long minutes = totalSeconds / SECONDS_PER_MINUTE;
        long seconds = totalSeconds % SECONDS_PER_MINUTE;
        return String.format("%02d:%02d", minutes, seconds);
    }

    /**
     * Returns whether the game is currently paused.
     *
     * @return {@code true} if paused, {@code false} otherwise
     */
    public boolean isPaused() { return paused; }

    /**
     * Returns whether the player has lost the game.
     *
     * @return {@code true} if all health points have been lost, {@code false} otherwise
     */
    public boolean isLost() { return lost; }

    /**
     * Returns whether the player has completed all levels.
     *
     * @return {@code true} if the game has been won, {@code false} otherwise
     */
    public boolean isWon() { return won; }

    /**
     * Returns the player-controlled Yogi instance on the current level.
     *
     * @return current {@link Yogi} instance
     */
    public Yogi getYogi() { return yogi; }

    /**
     * Returns an unmodifiable list of walls on the current level.
     *
     * @return unmodifiable list of {@link Wall} objects
     */
    public List<Wall> getWalls() { return Collections.unmodifiableList(walls); }

    /**
     * Returns an unmodifiable list of patrolling rangers on the current level.
     *
     * @return unmodifiable list of {@link Enemy} objects
     */
    public List<Enemy> getEnemies() { return Collections.unmodifiableList(enemies); }

    /**
     * Returns an unmodifiable list of picnic baskets on the current level.
     *
     * @return unmodifiable list of {@link Coin} objects
     */
    public List<Coin> getCoins() { return Collections.unmodifiableList(coins); }

    /**
     * Returns an unmodifiable list of health pickups on the current level.
     *
     * @return unmodifiable list of {@link Heal} objects
     */
    public List<Heal> getHeals() { return Collections.unmodifiableList(heals); }

    /**
     * Returns the total number of picnic baskets collected in this session.
     *
     * @return collected basket count
     */
    public int getCollectedCoins() { return collectedCoins; }

    /**
     * Returns the zero-based index of the currently active level.
     *
     * @return current level index
     */
    public int getLevelIndex() { return levelIndex; }

    /**
     * Returns Yogi's remaining health points.
     *
     * @return remaining health points
     */
    public int getHealthPoints() { return healthPoints; }

    private void loadLevel(int index) {
        levelIndex = index;
        level = new Level(index);
        yogi = level.getYogi();
        enemies = level.getEnemies();
        walls = level.getWalls();
        coins = level.getCoins();
        heals = level.getHeals();
    }

    private void updateTimer() {
        long now = System.nanoTime();
        if (!paused) {
            elapsedNanos += now - lastTimeNanos;
        }
        lastTimeNanos = now;
    }

    private void resetTimer() {
        elapsedNanos = 0;
        lastTimeNanos = System.nanoTime();
    }

    private void moveEnemies() {
        for (Enemy enemy : enemies) {
            enemy.move();
        }
    }

    private void handleEnemyWallCollisions() {
        for (Enemy enemy : enemies) {
            for (Wall wall : walls) {
                if (enemy.collides(wall)) {
                    enemy.switchDirection();
                    enemy.move();
                    break;
                }
            }
        }
    }

    private void handleYogiDetection() {
        for (Enemy enemy : enemies) {
            if (enemy.canSpot(yogi, walls)) {
                healthPoints--;
                if (healthPoints <= 0) {
                    lost = true;
                } else {
                    yogi.respawn();
                }
                return;
            }
        }
    }

    private void handleYogiPickups() {
        collectCoins();
        collectHeals();
    }

    private void collectCoins() {
        for (Coin coin : coins) {
            if (coin.collides(yogi) && !coin.isGathered()) {
                coin.gather();
                collectedCoins++;
            }
        }
    }

    private void collectHeals() {
        for (Heal heal : heals) {
            if (heal.collides(yogi) && !heal.isGathered() && healthPoints < MAX_HEALTH_POINTS) {
                heal.gather();
                healthPoints++;
            }
        }
    }

    private void moveYogi() {
        yogi.setSpeed();
        yogi.moveHorizontally();
        if (collidesWithWall()) {
            yogi.moveBy(-yogi.getHorizontalSpeed(), 0);
        }

        yogi.moveVertically();
        if (collidesWithWall()) {
            yogi.moveBy(0, -yogi.getVerticalSpeed());
        }
    }

    private boolean collidesWithWall() {
        for (Wall wall : walls) {
            if (yogi.collides(wall)) {
                return true;
            }
        }
        return false;
    }

    private void checkLevelCompletion() {
        if (!level.isCleared()) {
            return;
        }
        if (levelIndex < TOTAL_LEVELS - 1) {
            loadLevel(levelIndex + 1);
        } else {
            won = true;
        }
    }
}