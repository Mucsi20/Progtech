package View;

import java.awt.*;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Semi-transparent overlay displayed when the player pauses the game.
 */
public class PauseMenu extends JPanel {
    private static final Color OVERLAY_COLOR = new Color(0, 0, 0, 150);

    /**
     * Creates the pause menu overlay.
     *
     * @param onResume   callback invoked when Resume is pressed
     * @param onMainMenu callback invoked when Main Menu is pressed
     * @param onQuit     callback invoked when Quit is pressed
     */
    public PauseMenu(Runnable onResume, Runnable onMainMenu, Runnable onQuit) {
        setLayout(new GridBagLayout());
        setOpaque(false);
        setVisible(false);

        JPanel container = new JPanel(new BorderLayout(0, 20));
        container.setOpaque(false);

        JLabel title = new JLabel("PAUSED", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        container.add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 12));
        buttonPanel.setOpaque(false);
        buttonPanel.add(createButton("Resume", onResume));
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
     * Paints the semi-transparent dark backdrop behind the pause controls.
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
}