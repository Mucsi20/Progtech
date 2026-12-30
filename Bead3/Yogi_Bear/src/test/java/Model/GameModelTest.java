package Model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameModelTest {

    @TempDir
    Path tempDirectory;

    private Database createTestDatabase(String fileName) {
        return new Database("jdbc:sqlite:" + tempDirectory.resolve(fileName));
    }

    @Test
    void initialStateLoadsLevelAndDefaultValues() {
        Database database = createTestDatabase("init.db");

        GameModel model = new GameModel(0, database);

        assertEquals(0, model.getLevelIndex());
        assertEquals(3, model.getHealthPoints());
        assertEquals(0, model.getCollectedCoins());
        assertFalse(model.isPaused());
        assertFalse(model.isLost());
        assertFalse(model.isWon());
        assertNotNull(model.getYogi());
        assertNotNull(model.getWalls());
        assertNotNull(model.getEnemies());
        assertNotNull(model.getCoins());
        assertNotNull(model.getHeals());
    }

    @Test
    void togglePausedSwitchesPauseStateAndFreezesMovement() {
        GameModel model = new GameModel(0, createTestDatabase("pause.db"));
        int initialX = model.getYogi().getX();
        int initialY = model.getYogi().getY();
        model.setYogiInput(1, 0);

        model.togglePaused();
        model.advanceFrame();

        assertTrue(model.isPaused());
        assertEquals(initialX, model.getYogi().getX());
        assertEquals(initialY, model.getYogi().getY());
    }

    @Test
    void getFormattedTimeReturnsMinutesAndSecondsFormat() {
        GameModel model = new GameModel(0, createTestDatabase("time.db"));

        String formattedTime = model.getFormattedTime();

        assertTrue(formattedTime.matches("\\d{2}:\\d{2}"));
    }

    @Test
    void saveScorePersistsOnceAndUpdatesScoreSummary() {
        Database database = createTestDatabase("save.db");
        GameModel model = new GameModel(0, database);

        model.saveScore("  Yogi  ");
        model.saveScore("DuplicateAttempt");
        String[][] rows = database.getTopScores();
        Score score = model.getScore();

        assertEquals(1, rows.length);
        assertEquals("Yogi", rows[0][0]);
        assertTrue(score.toFormattedString().startsWith("Yogi\n"));
    }

    @Test
    void saveScoreIgnoresBlankOrNullNames() {
        Database database = createTestDatabase("blank.db");
        GameModel model = new GameModel(0, database);

        model.saveScore(null);
        model.saveScore("   ");

        assertEquals(0, database.getTopScores().length);
    }

    @Test
    void entityListGettersReturnUnmodifiableLists() {
        GameModel model = new GameModel(0, createTestDatabase("unmodifiable.db"));

        assertThrows(UnsupportedOperationException.class, () -> model.getWalls().clear());
        assertThrows(UnsupportedOperationException.class, () -> model.getEnemies().clear());
        assertThrows(UnsupportedOperationException.class, () -> model.getCoins().clear());
        assertThrows(UnsupportedOperationException.class, () -> model.getHeals().clear());
    }
}