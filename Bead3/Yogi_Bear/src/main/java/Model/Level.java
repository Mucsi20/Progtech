package Model;

import java.io.*;
import java.lang.reflect.Array;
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
    private final ArrayList<Heal> heals;
    private char[][] entities;
    private int levelIndex;
    private static final String LEVEL_PATH_PREFIX = "/levels/level";
    private static final int GRID_SIZE = 64;

    public Level(int levelIndex) throws IOException {
        entities = new char[16][30];
        this.levelIndex = levelIndex;
        enemies = new ArrayList<>();
        walls = new ArrayList<>();
        coins = new ArrayList<>();
        heals = new ArrayList<>();
        buildLevel();
        setEnemyAxis();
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

    public ArrayList<Heal> getHeals(){return heals;}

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
                        case 'H' -> heals.add(new Heal(pos));
                    }
                    entities[row][col] = line.charAt(col);
                }
                row++;
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read level: " + resourcePath, e);
        }
    }

    private void setEnemyAxis(){
        for (Enemy enemy : enemies){
            int[] freeSpaceAlongDirections = new int[4];
            //East (0)
            for(int i = enemy.getX()/GRID_SIZE; i < 30; i++){
                if (entities[enemy.getY()/GRID_SIZE][i] != 'R' && entities[enemy.getY()/GRID_SIZE][i] != 'T'){
                    freeSpaceAlongDirections[0]++;
                }
                else{
                    break;
                }
            }
            //West (1)
            for(int i = enemy.getX()/GRID_SIZE; i >= 0; i--){
                if (entities[enemy.getY()/GRID_SIZE][i] != 'R' && entities[enemy.getY()/GRID_SIZE][i] != 'T'){
                    freeSpaceAlongDirections[1]++;
                }
                else{
                    break;
                }
            }
            //South (2)
            for(int i = enemy.getY()/GRID_SIZE; i < 17; i++){
                if (entities[i][enemy.getX()/GRID_SIZE] != 'R' && entities[i][enemy.getX()/GRID_SIZE] != 'T'){
                    freeSpaceAlongDirections[2]++;
                }
                else{
                    break;
                }
            }
            //North (3)
            for(int i = enemy.getY()/GRID_SIZE; i >= 0; i--){
                if (entities[i][enemy.getX()/GRID_SIZE] != 'R' && entities[i][enemy.getX()/GRID_SIZE] != 'T'){
                    freeSpaceAlongDirections[3]++;
                }
                else{
                    break;
                }
            }
            int max = 0;
            int maxIndex = 0;
            for (int i = 0; i < 4; i++) {
                int current = freeSpaceAlongDirections[i];
                if (current > max) {
                    max = current;
                    maxIndex = i;
                }
            }
            switch (maxIndex){
                case 0: enemy.setHorizontal_direction(1);
                    break;
                case 1: enemy.setHorizontal_direction(-1);
                    break;
                case 2: enemy.setVertical_direction(1);
                    break;
                case 3: enemy.setVertical_direction(-1);
                    break;
            }
        }
    }
}
