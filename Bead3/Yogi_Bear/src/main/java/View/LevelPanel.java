package View;

import javax.swing.*;
import java.awt.*;

/**
 * Setup screen where players enter their names and choose a board size before starting a match.
 */
public class LevelPanel extends JPanel {
    MainFrame frame;
    public LevelPanel(MainFrame frame){
        this.frame = frame;
        int levels = 16;
        JButton[] levelButtons = new JButton[levels];
        for (int i = 0; i < levels; i++){
            levelButtons[i] = new JButton(""+(i+1));
            levelButtons[i].addActionListener(e -> {
                frame.SetView(new GamePanel(frame));
            });
        }

        JButton backBtn = new JButton("Back");
        Dimension defBtnDim = new Dimension(250, 60);
        backBtn.setPreferredSize(defBtnDim);
        backBtn.setMaximumSize(defBtnDim);
        backBtn.setMinimumSize(defBtnDim);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> {
            frame.SetView(new MenuPanel(frame));
        });

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel levelGrid = new JPanel(new GridLayout(4,4,10,10));
        Dimension gridCellSize = new Dimension(40, 40);

        for (JButton btn : levelButtons) {
            btn.setPreferredSize(gridCellSize);
            btn.setMaximumSize(gridCellSize);
            btn.setMinimumSize(gridCellSize);
            levelGrid.add(btn);
        }
        this.add(Box.createVerticalGlue());
        this.add(new JLabel("Select level"));
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(levelGrid);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(backBtn);
        this.add(Box.createVerticalGlue());
    }
}