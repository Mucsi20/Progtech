package View;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.IOException;
import java.io.InputStream;
import java.text.AttributedCharacterIterator;

public class MenuPanel extends JPanel {
    private MainFrame frame;
    private BufferedImage backgroundImage;

    public MenuPanel(MainFrame frame){
        this.frame = frame;
        backgroundImage = loadImage("/images/MenuBackground.png");

        JButton playBtn = new JButton("Play");
        JButton historyBtn = new JButton("History");
        JButton quitBtn = new JButton("Quit");

        playBtn.addActionListener(e -> {
            frame.setView(new LevelPanel(frame));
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

    private BufferedImage loadImage(String path) {
        try (InputStream in = getClass().getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Image not found: " + path);
            }
            return ImageIO.read(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load image: " + path, e);
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(backgroundImage, 0, 0, this);
    }
}
