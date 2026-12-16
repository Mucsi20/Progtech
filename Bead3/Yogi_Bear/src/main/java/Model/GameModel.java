package Model;

import java.io.IOException;
import java.util.ArrayList;

public class GameModel {
    private boolean paused;
    private Level level;
    private Yogi yogi;
    private ArrayList<Enemy> enemies;
    private ArrayList<Coin> coins;
    private ArrayList<Wall> walls;
    private int collectedCoins = 0;
    private int totalLevels;
    private int levelIndex;

    public GameModel(int levelIndex){
        this.levelIndex = levelIndex;
        totalLevels = 16; //to be expanded
        try {
            level = new Level(levelIndex);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        yogi = level.getYogi();
        enemies = level.getEnemies();
        walls = level.getWalls();
    }

    public void advanceFrame() throws IOException {
        if (!paused) {
            //gameplay loop
        }
        if (level.isCleared()) {
            if (levelIndex < totalLevels-1){
                level = new Level(levelIndex + 1);
            }
        }
    }

    public void setYogiHorizontal(double x) {
        yogi.setHorizontalSpeed(x);
    }
    public void setYogiVertical(double y){
        yogi.setVerticalSpeed(y);
    }

    public void stopYogi() {
        yogi.setVerticalSpeed(0);
        yogi.setHorizontalSpeed(0);
    }

    public void togglePaused() {
        paused = !paused;
    }

    private void coinCollisionCheck(){
        for (Coin coin : coins){
            if (coin.collides(yogi)){
                coin.gather();
                collectedCoins++;
            }
        }
    }

    private void enemyCollisionCheck(){
        for (Enemy enemy : enemies){
            if (enemy.collides(yogi)){
                yogi.respawn();
                yogi.reduceHp();
            }
        }
    }
}
