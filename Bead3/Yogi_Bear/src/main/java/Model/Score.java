package Model;

public class Score {
    private final int coins;
    private final String time;
    private final String name;
    private final int level;

    public Score(int coins, String time, String name, int level) {
        this.coins = coins;
        this.time = time;
        this.name = name;
        this.level = level;
    }

    public String toFormattedString() {
        String nameLine = (name == null || name.isBlank()) ? "" : name + "\n";
        return nameLine + "Baskets: " + coins + "\nLevel " + level + "\n" + time;
    }
}