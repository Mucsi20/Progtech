package Model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DatabaseTest {

    @TempDir
    Path tempDirectory;

    @Test
    void getTopScoresReturnsAtMostTenEntriesOrderedByCoinsDescending() {
        String url = "jdbc:sqlite:" + tempDirectory.resolve("top10.db");
        Database database = new Database(url);
        for (int i = 1; i <= 12; i++) {
            database.insert("Player" + i, i * 10, 1, "00:30", i % 2 == 0);
        }

        String[][] topScores = database.getTopScores();

        assertEquals(10, topScores.length);
        assertEquals("Player12", topScores[0][0]);
        assertEquals("120", topScores[0][1]);
        assertEquals("Yes", topScores[0][4]);
        assertEquals("Player3", topScores[9][0]);
        assertEquals("30", topScores[9][1]);
        assertEquals("No", topScores[9][4]);
    }

    @Test
    void insertPreservesCommasInPlayerNames() {
        String url = "jdbc:sqlite:" + tempDirectory.resolve("commas.db");
        Database database = new Database(url);

        database.insert("Bear, Yogi", 25, 2, "01:10", true);
        String[][] topScores = database.getTopScores();

        assertEquals(1, topScores.length);
        assertEquals("Bear, Yogi", topScores[0][0]);
        assertEquals("25", topScores[0][1]);
    }
}