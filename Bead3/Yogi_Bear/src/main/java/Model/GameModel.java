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
        loadLevel(levelIndex);
        yogi = level.getYogi();
        enemies = level.getEnemies();
        walls = level.getWalls();
        coins = level.getCoins();
    }

    public void advanceFrame() {
        if (!paused) {
            yogi.move();
            enemyCollisionCheck();
            moveEnemies();
        }
        if (level.isCleared()) {
            if (levelIndex < totalLevels-1){
                loadLevel(levelIndex+1);
            }
        }
    }

    private void loadLevel(int index) {
        try {
            level = new Level(index);
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read level " + index, ex);
        }
    }

    public void setYogiInput(int x, int y) {
        yogi.setInput(x, y);
    }

    public void stopYogi() {
        yogi.setSpeed(0);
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
            for (Wall wall: walls){
                if (enemy.collides(wall)){
                    enemy.switchDirection();
                    enemy.move();
                }
            }
        }
    }

    private void moveEnemies(){
        for (Enemy enemy: enemies){
            enemy.move();
        }
    }

    public boolean isPaused(){return paused;}
    public Yogi getYogi(){return yogi;}
    public ArrayList<Wall> getWalls(){return walls;}
    public ArrayList<Enemy> getEnemies(){return enemies;}
    public ArrayList<Coin> getCoins(){return coins;}
}
