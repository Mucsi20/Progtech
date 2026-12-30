package Model;

/**
 * Immutable summary of a finished game session used for end-screen presentation.
 */
public class Score {
    private final int coins;
    private final String time;
    private final String name;
    private final int level;

    /**
     * Creates a score summary.
     *
     * @param coins number of collected picnic baskets
     * @param time  formatted elapsed time ({@code mm:ss})
     * @param name  player name, or blank if not saved
     * @param level level reached (1-based)
     */
    public Score(int coins, String time, String name, int level) {
        this.coins = coins;
        this.time = time;
        this.name = name;
        this.level = level;
    }

    /**
     * Formats the score details as a multi-line display string.
     *
     * @return newline-separated summary of player name, collected baskets, level, and elapsed time
     */
    public String toFormattedString() {
        String nameLine = (name == null || name.isBlank()) ? "" : name + "\n";
        return nameLine + "Baskets: " + coins + "\nLevel " + level + "\n" + time;
    }
}