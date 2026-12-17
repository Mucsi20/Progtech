package Model;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

final class Level {
    private final ArrayList<Enemy> enemies;
    private Yogi yogi;
    private final ArrayList<Wall> walls;
    private final ArrayList<Coin> coins;
    private int levelIndex;
    private static final String LEVEL_PATH_PREFIX = "/levels/level";
    private static final int GRID_SIZE = 64;

    public Level(int levelIndex) throws IOException {
        this.levelIndex = levelIndex;
        enemies = new ArrayList<>();
        walls = new ArrayList<>();
        coins = new ArrayList<>();
        buildLevel();
    }

    public boolean isCleared() {
        for (Coin coin : coins){
            if (!coin.isGathered()){
                return false;
            }
        }
        return true;
    }

    public Yogi getYogi(){
        return yogi;
    }

    public ArrayList<Enemy> getEnemies(){
        return enemies;
    }

    public ArrayList<Coin> getCoins(){
        return coins;
    }

    public ArrayList<Wall> getWalls(){
        return walls;
    }

    private void buildLevel() {
        String resourcePath = LEVEL_PATH_PREFIX + (levelIndex + 1) + ".txt";
        InputStream in = getClass().getResourceAsStream(resourcePath);

        if (in == null) {
            throw new IllegalStateException("Level file not found on classpath: " + resourcePath);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            int row = 0;
            while ((line = reader.readLine()) != null) {
                for (int col = 0; col < line.length(); col++) {
                    Position pos = new Position(col*GRID_SIZE, row*GRID_SIZE);
                    switch (line.charAt(col)) {
                        case 'T' -> walls.add(new Wall(pos, Wall.WallType.tree));
                        case 'R' -> walls.add(new Wall(pos, Wall.WallType.rock));
                        case 'Y' -> yogi = new Yogi(pos);
                        case 'C' -> coins.add(new Coin(pos));
                        case 'E' -> enemies.add(new Enemy(pos));
                    }
                }
                row++;
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read level: " + resourcePath, e);
        }
    }
}
