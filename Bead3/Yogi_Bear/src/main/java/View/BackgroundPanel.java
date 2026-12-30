package View;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

abstract class BackgroundPanel extends JPanel {
    private final BufferedImage backgroundImage;

    protected BackgroundPanel(String backgroundImagePath) {
        this.backgroundImage = loadImage(backgroundImagePath);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2d = (Graphics2D) graphics.create();
        try {
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } finally {
            g2d.dispose();
        }
    }

    private BufferedImage loadImage(String path) {
        try (InputStream inputStream = getClass().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new IllegalStateException("Image not found: " + path);
            }
            return ImageIO.read(inputStream);
        } catch (IOException exception) {
            throw new RuntimeException("Failed to load image: " + path, exception);
        }
    }
}