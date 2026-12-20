package Model;

public class Yogi extends Sprite{
    private int base_speed = 5;
    private int horizontal_speed = 0;
    private int vertical_speed = 0;
    private int horizontal_input;
    private int vertical_input;
    private Position spawnPos;
    private int hp;

    private static final double SquareRootTwo = Math.sqrt(2);
    public Yogi(Position position){
        super(position, new Size(50,50));
        spawnPos = position;
        this.hp = 3;
    }
    public void setSpeed(){
        horizontal_speed = Math.toIntExact(Math.round((horizontal_input * base_speed) / Math.pow(SquareRootTwo, Math.abs(vertical_input))));
        vertical_speed = Math.toIntExact(Math.round((vertical_input * base_speed) / Math.pow(SquareRootTwo, Math.abs(horizontal_input))));
    }
    public void setSpeed(int speed){
        horizontal_speed = speed;
        vertical_speed = speed;
    }

    private void moveHorizontally() {
        moveBy(horizontal_speed, 0);
    }

    private void moveVertically() {
        moveBy(0, vertical_speed);
    }

    public int getHorizontal_speed(){return this.horizontal_speed;}

    public int getVertical_speed(){return this.vertical_speed;}

    public int getHp(){return this.hp;}

    public void reduceHp(){this.hp--;}

    public void respawn(){
        moveTo(spawnPos.getX(), spawnPos.getY());
        System.out.println("respawn!");
    }

    public void move(){
        setSpeed();
        moveHorizontally();
        moveVertically();
    }
    public void setInput(int x, int y){
        horizontal_input = x;
        vertical_input = y;
    }
}
