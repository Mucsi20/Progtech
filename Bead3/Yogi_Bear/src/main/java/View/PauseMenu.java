package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PauseMenu extends JPanel {
    private static final Color OVERLAY_COLOR = new Color(0, 0, 0, 150);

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
        button.setFocusable(false); // Prevents buttons from stealing keyboard focus
        button.addActionListener(e -> action.run());
        return button;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(OVERLAY_COLOR);
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}