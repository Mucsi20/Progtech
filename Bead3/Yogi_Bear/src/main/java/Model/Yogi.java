package Model;

public class Yogi extends Sprite{
    private double base_speed = 1;
    private double horizontal_speed = 0;
    private double vertical_speed = 0;
    private Position pos;
    private Position spawnPos;
    private int hp;
    public Yogi(Position position){
        super(position, new Size(64,64));
        spawnPos = position;
        this.hp = 3;
    }
    public void setHorizontalSpeed(double speed){
        this.horizontal_speed = speed;
    }
    public void setVerticalSpeed(double speed){
        this.vertical_speed = speed;
    }
    public double getHorizontal_speed(){return this.horizontal_speed;}
    public double getVertical_speed(){return this.vertical_speed;}
    public int getHp(){return this.hp;}
    public void reduceHp(){this.hp--;}
    public void respawn(){this.pos = this.spawnPos;}

}
