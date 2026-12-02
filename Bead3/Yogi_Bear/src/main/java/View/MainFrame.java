package View;

import Model.GameModel;

import javax.swing.*;
import java.awt.*;

public class MainFrame {
    public MainFrame(GameModel model, int framesPerSecond) {
        JFrame frame = new JFrame("Yogi Bear");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel(model, framesPerSecond);
        frame.getContentPane().add(gamePanel);
        frame.setPreferredSize(new Dimension(model.getBoardWidth(), model.getBoardHeight()));
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        gamePanel.requestFocusInWindow();
    }
}
