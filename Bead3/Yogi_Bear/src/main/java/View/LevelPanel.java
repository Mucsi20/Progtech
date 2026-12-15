package View;

import javax.swing.*;
import java.awt.*;
import java.nio.channels.SelectableChannel;
import java.util.Objects;

/**
 * Setup screen where players enter their names and choose a board size before starting a match.
 */
public class LevelPanel extends JPanel {
    MainFrame frame;
    public LevelPanel(MainFrame frame){
        this.frame = frame;

        JLabel nameWarning = new JLabel("Please write a player name");
        nameWarning.setForeground(Color.RED);
        nameWarning.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameWarning.setVisible(false);
        JTextField nameField = new JTextField("Player name");
        Dimension fieldSize = new Dimension(250, 30);
        nameField.setPreferredSize(fieldSize);
        nameField.setMaximumSize(fieldSize);
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel selectLevelLabel = new JLabel("Select level");
        selectLevelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        int levels = 16;
        JButton[] levelButtons = new JButton[levels];
        for (int i = 0; i < levels; i++){
            String levelPath = "level"+i+".txt";
            levelButtons[i] = new JButton(""+(i+1));
            levelButtons[i].addActionListener(e -> {
                if (!Objects.equals(nameField.getText(), "Player name")){
                    frame.SetView(new GamePanel(frame, levelPath));
                }
                else{
                    nameWarning.setVisible(true);
                }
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
        JPanel levelGrid = new JPanel(new GridLayout(0,4,10,10));
        Dimension gridCellSize = new Dimension(40, 40);

        for (JButton btn : levelButtons) {
            btn.setPreferredSize(gridCellSize);
            btn.setMaximumSize(gridCellSize);
            btn.setMinimumSize(gridCellSize);
            btn.setMargin(new Insets(0, 0, 0, 0));
            levelGrid.add(btn);
        }
        levelGrid.setMaximumSize(levelGrid.getPreferredSize());
        levelGrid.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(Box.createVerticalGlue());
        this.add(nameWarning);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(nameField);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(selectLevelLabel);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(levelGrid);
        this.add(Box.createRigidArea(new Dimension(0, 10)));
        this.add(backBtn);
        this.add(Box.createVerticalGlue());
    }
}