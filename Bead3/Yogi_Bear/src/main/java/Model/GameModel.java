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
    private ArrayList<Heal> heals;
    private int collectedCoins = 0;
    private int totalLevels;
    private int levelIndex;
    private int hp;
    private long elapsedNanos = 0;
    private long lastTimeNanos = System.nanoTime();

    public boolean lost = false;
    public boolean won = false;

    public GameModel(int levelIndex){
        hp = 3;
        resetTimer();
        this.levelIndex = levelIndex;
        totalLevels = 16; //to be expanded
        loadLevel(levelIndex);
    }

    private void loadLevel(int index) {
        try {
            levelIndex = index;
            level = new Level(index);
            yogi = level.getYogi();
            enemies = level.getEnemies();
            walls = level.getWalls();
            coins = level.getCoins();
            heals = level.getHeals();
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read level " + index, ex);
        }
    }

    private void enemyCollisionCheck(){
        for (Enemy enemy : enemies){
            if (enemy.collides(yogi)){
                hp--;
                if (hp <= 0){
                    lost = true;
                }else{
                    yogi.respawn();
                }
            }
            for (Wall wall: walls){
                if (enemy.collides(wall)){
                    enemy.switchDirection();
                    enemy.move();
                }
            }
        }
    }

    private void yogiCollisionCheck(){
        for (Coin coin : coins){
            if (coin.collides(yogi) && !coin.isGathered()){
                coin.gather();
                collectedCoins++;
            }
        }
        for (Heal heal: heals){
            if (heal.collides(yogi) && !heal.isGathered() && hp < 3){
                heal.gather();
                hp++;
            }
        }
    }

    private void moveEnemies(){
        for (Enemy enemy: enemies){
            enemy.move();
        }
    }

    private void moveYogi(){
        yogi.setSpeed();
        yogi.moveHorizontally();
        if (collidesWithWall()) {
            yogi.moveBy(-yogi.getHorizontal_speed(), 0);
        }

        yogi.moveVertically();
        if (collidesWithWall()) {
            yogi.moveBy(0, -yogi.getVertical_speed());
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

    public String getFormattedTime() {
        long totalSeconds = elapsedNanos / 1_000_000_000L;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public void advanceFrame() {
        updateTimer();
        if (!paused) {
            enemyCollisionCheck();
            moveEnemies();
            yogiCollisionCheck();
            moveYogi();
        }
        if (level.isCleared()) {
            if (levelIndex < totalLevels-1){
                loadLevel(levelIndex+1);
            }
            else{
                won = true;
            }
        }
    }

    public void updateTimer() {
        long now = System.nanoTime();
        if (!paused) {
            elapsedNanos += now - lastTimeNanos;
        }
        lastTimeNanos = now;
    }

    public void resetTimer() {
        elapsedNanos = 0;
        lastTimeNanos = System.nanoTime();
    }

    public void setYogiInput(int x, int y) {
        yogi.setInput(x, y);
    }

    public void stopYogi() {
        yogi.setSpeed(0);
    }

    public void togglePaused() {
        updateTimer();
        paused = !paused;
    }

    public boolean isPaused(){return paused;}
    public Yogi getYogi(){return yogi;}
    public ArrayList<Wall> getWalls(){return walls;}
    public ArrayList<Enemy> getEnemies(){return enemies;}
    public ArrayList<Coin> getCoins(){return coins;}
    public ArrayList<Heal> getHeals(){return heals;}
    public int getCollectedCoins(){return collectedCoins;}
    public int getLevelIndex(){return levelIndex;}
    public int getHp(){return this.hp;}
}
