package View;

import javax.swing.*;
import java.awt.*;

/**
 * Level selection screen displaying a grid of playable levels.
 */
public class LevelPanel extends BackgroundPanel {
    private static final int LEVEL_COUNT = 16;

    /**
     * Creates the level selection panel.
     *
     * @param frame parent {@link MainFrame} used for view switching
     */
    public LevelPanel(MainFrame frame) {
        super("/images/levelSelectBackground.png");

        JLabel selectLevelLabel = new JLabel("Select level");
        selectLevelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel levelGrid = createLevelGrid(frame);
        JButton backButton = createBackButton(frame);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());
        add(selectLevelLabel);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(levelGrid);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(backButton);
        add(Box.createVerticalGlue());
    }

    private JPanel createLevelGrid(MainFrame frame) {
        JPanel levelGrid = new JPanel(new GridLayout(0, 4, 10, 10));
        Dimension gridCellSize = new Dimension(40, 40);

        for (int i = 0; i < LEVEL_COUNT; i++) {
            final int levelIndex = i;
            JButton levelButton = new JButton(String.valueOf(i + 1));
            levelButton.setPreferredSize(gridCellSize);
            levelButton.setMaximumSize(gridCellSize);
            levelButton.setMinimumSize(gridCellSize);
            levelButton.setMargin(new Insets(0, 0, 0, 0));
            levelButton.addActionListener(event -> frame.setView(new GamePanel(frame, levelIndex)));
            levelGrid.add(levelButton);
        }

        levelGrid.setMaximumSize(levelGrid.getPreferredSize());
        levelGrid.setAlignmentX(Component.CENTER_ALIGNMENT);
        return levelGrid;
    }

    private JButton createBackButton(MainFrame frame) {
        JButton backButton = new JButton("Back");
        Dimension buttonDimension = new Dimension(250, 60);
        backButton.setPreferredSize(buttonDimension);
        backButton.setMaximumSize(buttonDimension);
        backButton.setMinimumSize(buttonDimension);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(event -> frame.setView(new MenuPanel(frame)));
        return backButton;
    }
}