package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreTest {

    @Test
    void toFormattedStringIncludesPlayerNameWhenPresent() {
        Score score = new Score(12, "01:35", "Yogi", 3);

        String formatted = score.toFormattedString();

        assertEquals("Yogi\nBaskets: 12\nLevel 3\n01:35", formatted);
    }

    @Test
    void toFormattedStringOmitsNameLineWhenBlank() {
        Score score = new Score(5, "00:42", "   ", 1);

        String formatted = score.toFormattedString();

        assertEquals("Baskets: 5\nLevel 1\n00:42", formatted);
    }
}