package View;

import javax.swing.*;
import java.awt.*;

public class EndGamePanel extends JPanel {
    private static final Color OVERLAY_COLOR = new Color(0, 0, 0, 150);

    public EndGamePanel(boolean victory, int score, int time, Runnable onMainMenu, Runnable onQuit) {
        setLayout(new GridBagLayout());
        setOpaque(false);
        setVisible(false);

        JPanel container = new JPanel(new BorderLayout(0, 20));
        container.setOpaque(false);

        if (victory){
            container.add(createLabel("Victory!", Color.green), BorderLayout.NORTH);
        }else{
            container.add(createLabel("Game Over", Color.red), BorderLayout.NORTH);
        }

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 12));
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

    private JLabel createLabel(String prompt, Color color){
        JLabel label = new JLabel(prompt, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 32));
        label.setForeground(color);
        return label;
    }
}