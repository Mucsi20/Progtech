package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages SQLite persistence for storing and retrieving player high scores.
 */
public class Database {
    private static final String DEFAULT_URL = "jdbc:sqlite:scores.db";
    private static final int TOP_SCORE_LIMIT = 10;

    private final String databaseUrl;

    /**
     * Creates a database handler connected to the default {@code scores.db} SQLite file.
     */
    public Database() {
        this(DEFAULT_URL);
    }

    /**
     * Creates a database handler using the specified JDBC URL and ensures the scores table exists.
     *
     * @param databaseUrl JDBC connection URL for the SQLite database
     */
    public Database(String databaseUrl) {
        this.databaseUrl = databaseUrl;
        createScoresTable();
    }

    /**
     * Inserts a game score entry into the database.
     *
     * @param name  player name
     * @param coins number of collected picnic baskets
     * @param level level reached (1-based)
     * @param time  formatted elapsed time ({@code mm:ss})
     * @param won   {@code true} if the player won the game, {@code false} otherwise
     */
    public void insert(String name, int coins, int level, String time, boolean won) {
        String sql = "INSERT INTO scores(name, coins, level, time, won) VALUES(?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, coins);
            statement.setInt(3, level);
            statement.setString(4, time);
            statement.setBoolean(5, won);
            statement.executeUpdate();
        } catch (SQLException exception) {
            System.err.println("Failed to insert score: " + exception.getMessage());
        }
    }

    /**
     * Retrieves up to the top 10 saved scores ordered by baskets collected descending,
     * level descending, and elapsed time ascending.
     *
     * @return two-dimensional string array containing the top score rows
     */
    public String[][] getTopScores() {
        String sql = "SELECT name, coins, level, time, won FROM scores "
                + "ORDER BY coins DESC, level DESC, time ASC "
                + "LIMIT ?";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, TOP_SCORE_LIMIT);
            try (ResultSet resultSet = statement.executeQuery()) {
                return readScoreRows(resultSet);
            }
        } catch (SQLException exception) {
            System.err.println("Failed to query top scores: " + exception.getMessage());
            return new String[0][0];
        }
    }

    private void createScoresTable() {
        String sql = "CREATE TABLE IF NOT EXISTS scores ("
                + "id INTEGER PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "coins INTEGER NOT NULL, "
                + "level INTEGER NOT NULL, "
                + "time TEXT NOT NULL, "
                + "won BOOLEAN NOT NULL"
                + ");";

        try (Connection connection = DriverManager.getConnection(databaseUrl);
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException exception) {
            System.err.println("Failed to create scores table: " + exception.getMessage());
        }
    }

    private String[][] readScoreRows(ResultSet resultSet) throws SQLException {
        List<String[]> rows = new ArrayList<>();
        while (resultSet.next()) {
            rows.add(new String[] {
                    resultSet.getString("name"),
                    String.valueOf(resultSet.getInt("coins")),
                    String.valueOf(resultSet.getInt("level")),
                    resultSet.getString("time"),
                    resultSet.getBoolean("won") ? "Yes" : "No"
            });
        }
        return rows.toArray(new String[0][]);
    }
}