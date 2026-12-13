package Model;

public class GameModel {
    private EnemyModel[] enemies;
    private final YogiModel yogi;
    private boolean paused;

    public GameModel(){
        yogi = new YogiModel(new Position(0,0),new Size(64,64));
    }
    public YogiModel getYogi(){
        return this.yogi;
    }
    public EnemyModel[] getEnemies(){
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
