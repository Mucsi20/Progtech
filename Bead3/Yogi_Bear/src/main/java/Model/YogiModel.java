package Model;

public class YogiModel extends Sprite{
    private double base_speed = 1;
    private double horizontal_speed = 0;
    private double vertical_speed = 0;
    private Position pos;
    public YogiModel(Position position, Size size){
        super(position, size);
    }
    public void setHorizontalSpeed(double speed){
        this.horizontal_speed = speed;
    }
    public void setVerticalSpeed(double speed){
        this.vertical_speed = speed;
    }
    public double getHorizontal_speed(){return this.horizontal_speed;}
    public double getVertical_speed(){return this.vertical_speed;}

}
