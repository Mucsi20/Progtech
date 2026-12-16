package Model;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
        try (BufferedReader reader = new BufferedReader(new FileReader("level"+levelIndex+".txt"))) {
            String line;
            int row = 0;
            while ((line = reader.readLine()) != null) {
                char[] lineArray = line.toCharArray();
                for (int col = 0; col < lineArray.length; col++){
                    char c = lineArray[col];
                    Position pos = new Position(col, row);
                    switch (c){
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
            throw new RuntimeException(e);
        }
    }
}
