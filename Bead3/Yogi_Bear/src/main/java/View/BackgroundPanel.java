package View;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * Abstract Swing panel that loads and renders a scaled background image using {@link Graphics2D}.
 */
abstract class BackgroundPanel extends JPanel {
    private final BufferedImage backgroundImage;

    /**
     * Loads the background image from the given classpath resource path.
     *
     * @param backgroundImagePath classpath resource path to the background image
     */
    protected BackgroundPanel(String backgroundImagePath) {
        this.backgroundImage = loadImage(backgroundImagePath);
    }

    /**
     * Paints the panel's background image scaled to fit the component bounds.
     *
     * @param graphics graphics context used for rendering
     */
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