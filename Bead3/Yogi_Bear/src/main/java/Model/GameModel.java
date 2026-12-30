package Model;

import java.util.Collections;
import java.util.List;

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

    public GameModel(int levelIndex) {
        this(levelIndex, new Database());
    }

    // Package-private constructor for injecting an isolated test database
    GameModel(int levelIndex, Database database) {
        this.database = database;
        this.healthPoints = MAX_HEALTH_POINTS;
        resetTimer();
        loadLevel(levelIndex);
    }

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

    public void saveScore(String playerName) {
        if (scoreSaved || playerName == null || playerName.isBlank()) {
            return;
        }
        this.playerName = playerName.trim();
        this.scoreSaved = true;
        database.insert(this.playerName, collectedCoins, levelIndex + 1, getFormattedTime(), won);
    }

    public void setYogiInput(int horizontalInput, int verticalInput) {
        yogi.setInput(horizontalInput, verticalInput);
    }

    public void togglePaused() {
        updateTimer();
        paused = !paused;
    }

    public Score getScore() {
        return new Score(collectedCoins, getFormattedTime(), playerName, levelIndex + 1);
    }

    public String getFormattedTime() {
        long totalSeconds = elapsedNanos / NANOSECONDS_PER_SECOND;
        long minutes = totalSeconds / SECONDS_PER_MINUTE;
        long seconds = totalSeconds % SECONDS_PER_MINUTE;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public boolean isPaused() { return paused; }
    public boolean isLost() { return lost; }
    public boolean isWon() { return won; }
    public Yogi getYogi() { return yogi; }
    public List<Wall> getWalls() { return Collections.unmodifiableList(walls); }
    public List<Enemy> getEnemies() { return Collections.unmodifiableList(enemies); }
    public List<Coin> getCoins() { return Collections.unmodifiableList(coins); }
    public List<Heal> getHeals() { return Collections.unmodifiableList(heals); }
    public int getCollectedCoins() { return collectedCoins; }
    public int getLevelIndex() { return levelIndex; }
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