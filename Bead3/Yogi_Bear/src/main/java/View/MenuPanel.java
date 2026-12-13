package View;

import Model.GameModel;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    private MainFrame frame;
    public MenuPanel(MainFrame frame){
        this.frame = frame;

        JButton playBtn = new JButton("Play");
        JButton historyBtn = new JButton("History");
        JButton quitBtn = new JButton("Quit");

        playBtn.addActionListener(e -> {
            frame.SetView(new LevelPanel(frame));
        });
        //historyButton
        quitBtn.addActionListener(e -> System.exit(0));

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        Dimension buttonSize = new Dimension(250, 60);
        JButton[] buttons = {playBtn, historyBtn ,quitBtn};

        for (JButton btn : buttons) {
            //btn.setFont(buttonFont);
            btn.setPreferredSize(buttonSize);
            btn.setMaximumSize(buttonSize);
            btn.setMinimumSize(buttonSize);

            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        this.add(Box.createVerticalGlue());
        this.add(playBtn);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(historyBtn);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(quitBtn);
        this.add(Box.createVerticalGlue());
    }
}
