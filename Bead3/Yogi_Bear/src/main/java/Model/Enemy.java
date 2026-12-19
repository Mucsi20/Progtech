package Model;

public class Enemy extends Sprite{
    private int base_speed = 6;
    private int horizontal_direction = 0;
    private int vertical_direction = 0;

    public Enemy(Position pos){
        super(pos, new Size(50,50));
    }

    public void switchDirection(){
        horizontal_direction = horizontal_direction * -1;
        vertical_direction = vertical_direction * -1;
    }

    public void move(){
        System.out.println(horizontal_direction + " - "+ vertical_direction);
        moveBy(horizontal_direction * base_speed, vertical_direction * base_speed);
    }

    public void setHorizontal_direction(int i){horizontal_direction = i;}
    public void setVertical_direction(int i){vertical_direction = i;}
    public int getSpeed(){return base_speed;};
    public int getHorizontal_direction(){return horizontal_direction;}
    public int getVertical_direction(){return vertical_direction;}
}
