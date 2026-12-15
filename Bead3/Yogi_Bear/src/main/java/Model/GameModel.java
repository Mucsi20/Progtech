package Model;

import java.io.IOException;

public class GameModel {
    private boolean paused;
    private Level level;

    public GameModel(String levelPath){
        try {
            level = new Level(levelPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public Yogi getYogi(){
        return this.yogi;
    }
    public Enemy[] getEnemies(){
        return this.enemies;
    }
    /*
    public void advanceFrame() {
        if (!paused) {
            //gameplay loop
        }
        if (level.isCleared()) {
            startLevel(nextLevelIndex());
        }
    }
    */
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


}
