package Model;

public class Score {
    private int coins;
    private String time;
    private String name;
    private int level;

    public Score(int coins, String time, String name, int level){
        this.coins = coins;
        this.time = time;
        this.name = name;
        this.level = level;
    }

    @Override
    public String toString() {
        return name+","+coins+","+level+","+time;
    }

    public String toFormattedString() {
        return name+"\nCoins: "+coins+"\nLevel "+level+"\n"+time;
    }
}
