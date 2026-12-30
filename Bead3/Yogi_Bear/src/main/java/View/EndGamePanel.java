package View;

import Model.Score;

import javax.swing.*;
import java.awt.*;

/**
 * Semi-transparent overlay displayed when the game ends in victory or game over,
 * presenting the final score summary and navigation buttons.
 */
public class EndGamePanel extends JPanel {
    private static final Color OVERLAY_COLOR = new Color(0, 0, 0, 150);

    /**
     * Creates an end-game overlay panel.
     *
     * @param victory    {@code true} to display a victory title, {@code false} for game over
     * @param score      final {@link Score} details to show
     * @param onMainMenu callback invoked when the Main Menu button is pressed
     * @param onQuit     callback invoked when the Quit button is pressed
     */
    public EndGamePanel(boolean victory, Score score, Runnable onMainMenu, Runnable onQuit) {
        setLayout(new GridBagLayout());
        setOpaque(false);
        setVisible(false);

        JPanel container = new JPanel(new BorderLayout(0, 20));
        container.setOpaque(false);

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);

        JLabel title = victory
                ? createLabel("Victory!", Color.GREEN)
                : createLabel("Game Over", Color.RED);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(16));

        for (String line : score.toFormattedString().split("\n")) {
            JLabel statLabel = createLabel(line, Color.WHITE);
            statLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
            statLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            headerPanel.add(statLabel);
            headerPanel.add(Box.createVerticalStrut(6));
        }

        container.add(headerPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 0, 12));
        buttonPanel.setOpaque(false);
        buttonPanel.add(createButton("Main Menu", onMainMenu));
        buttonPanel.add(createButton("Quit", onQuit));
        container.add(buttonPanel, BorderLayout.CENTER);

        add(container);
    }

    private JButton createButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(200, 40));
        button.setFocusable(false);
        button.addActionListener(e -> action.run());
        return button;
    }

    /**
     * Paints the semi-transparent dark backdrop behind the end-game menu.
     *
     * @param graphics graphics context used for rendering
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2d = (Graphics2D) graphics.create();
        try {
            g2d.setColor(OVERLAY_COLOR);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        } finally {
            g2d.dispose();
        }
    }

    private JLabel createLabel(String prompt, Color color) {
        JLabel label = new JLabel(prompt, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 32));
        label.setForeground(color);
        return label;
    }
}