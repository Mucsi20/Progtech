package arkanoid.view;

import arkanoid.model.ArkanoidModel;
import java.awt.Dimension;
import javax.swing.JFrame;

public class ArkanoidGUI {

    public ArkanoidGUI(ArkanoidModel model, int framesPerSecond) {
        JFrame frame = new JFrame("Arkanoid");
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
