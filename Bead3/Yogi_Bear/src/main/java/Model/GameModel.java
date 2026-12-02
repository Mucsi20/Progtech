package Model;

public class GameModel {
    private EnemyModel[] enemies;
    private YogiModel yogi;

    public GameModel(){

    }
    public YogiModel getYogi(){
        return this.yogi;
    }
    public EnemyModel[] getEnemies(){
        return this.enemies;
    }
}
