package Model;

public final class Position {
    private int x;
    private int y;

    Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    void moveBy(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    void moveTo(int newX, int newY) {
        x = newX;
        y = newY;
    }
}