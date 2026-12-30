package View;

import Model.Database;

import javax.swing.*;
import java.awt.*;

/**
 * High score screen displaying the top 10 saved results in a non-editable table.
 */
public class HistoryPanel extends BackgroundPanel {
    private static final String BACKGROUND_PATH = "/images/levelSelectBackground.png";
    private static final String[] COLUMN_HEADERS = {"Name", "Baskets", "Level", "Time", "Won"};
    private static final int TABLE_WIDTH = 960;
    private static final int TABLE_HEIGHT = 540;
    private static final int TABLE_ROW_HEIGHT = 28;
    private static final int TABLE_FONT_SIZE = 16;
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 60;
    private static final int VERTICAL_GAP = 10;

    /**
     * Creates the high score panel and populates the table with the top 10 entries.
     *
     * @param frame parent {@link MainFrame} used to return to the main menu
     */
    public HistoryPanel(MainFrame frame) {
        super(BACKGROUND_PATH);

        JLabel titleLabel = new JLabel("Top 10 High Scores");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JScrollPane tableScrollPane = createScoreScrollPane();
        JButton backButton = createBackButton(frame);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());
        add(titleLabel);
        add(Box.createRigidArea(new Dimension(0, VERTICAL_GAP)));
        add(tableScrollPane);
        add(Box.createRigidArea(new Dimension(0, VERTICAL_GAP)));
        add(backButton);
        add(Box.createVerticalGlue());
    }

    private JScrollPane createScoreScrollPane() {
        Database database = new Database();
        String[][] topScores = database.getTopScores();

        JTable scoreTable = new JTable(topScores, COLUMN_HEADERS) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        scoreTable.setFillsViewportHeight(true);
        scoreTable.setRowHeight(TABLE_ROW_HEIGHT);
        scoreTable.setFont(new Font("Arial", Font.PLAIN, TABLE_FONT_SIZE));

        JScrollPane scrollPane = new JScrollPane(scoreTable);
        Dimension tableDimension = new Dimension(TABLE_WIDTH, TABLE_HEIGHT);
        scrollPane.setPreferredSize(tableDimension);
        scrollPane.setMaximumSize(tableDimension);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        return scrollPane;
    }

    private JButton createBackButton(MainFrame frame) {
        JButton backButton = new JButton("Back");
        Dimension buttonDimension = new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT);
        backButton.setPreferredSize(buttonDimension);
        backButton.setMaximumSize(buttonDimension);
        backButton.setMinimumSize(buttonDimension);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(event -> frame.setView(new MenuPanel(frame)));
        return backButton;
    }
}