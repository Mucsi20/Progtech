package arkanoid.view;

import arkanoid.model.ArkanoidModel;
import arkanoid.model.Brick;
import arkanoid.model.Sprite;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

public class GamePanel extends JPanel {

    private static final int BRICK_TYPE_COUNT = 10;
    private static final String BACKGROUND_PATH = "data/images/background.jpg";
    private static final String PADDLE_PATH = "data/images/paddle.png";
    private static final String BALL_PATH = "data/images/ball.png";
    private static final String BRICK_PATH_PREFIX = "data/images/brick0";

    private final ArkanoidModel model;
    private final Image background;
    private final Image paddleImage;
    private final Image ballImage;
    private final Image[] brickImages;

    public GamePanel(ArkanoidModel model, int framesPerSecond) {
        this.model = model;
        background = loadImage(BACKGROUND_PATH);
        paddleImage = loadImage(PADDLE_PATH);
        ballImage = loadImage(BALL_PATH);
        brickImages = loadBrickImages();
        setFocusable(true);
        bindKeys();
        startFrameTimer(framesPerSecond);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        drawBackground(graphics);
        drawBricks(graphics);
        drawSprite(graphics, model.getPaddle(), paddleImage);
        drawSprite(graphics, model.getBall(), ballImage);
    }

    private Image[] loadBrickImages() {
        Image[] images = new Image[BRICK_TYPE_COUNT];
        for (int type = 0; type < images.length; type++) {
            images[type] = loadImage(BRICK_PATH_PREFIX + type + ".png");
        }
        return images;
    }

    private Image loadImage(String path) {
        return new ImageIcon(path).getImage();
    }

    private void bindKeys() {
        bind("LEFT", () -> model.movePaddleLeft());
        bind("RIGHT", () -> model.movePaddleRight());
        bind("DOWN", () -> model.stopPaddle());
        bind("ESCAPE", () -> model.togglePaused());
    }

    private void bind(String keyStroke, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyStroke), keyStroke);
        getActionMap().put(keyStroke, new KeyAction(action));
    }

    private void startFrameTimer(int framesPerSecond) {
        int millisecondsPerFrame = 1000 / framesPerSecond;
        Timer timer = new Timer(millisecondsPerFrame, new FrameListener());
        timer.start();
    }

    private void drawBackground(Graphics graphics) {
        graphics.drawImage(background, 0, 0, model.getBoardWidth(), model.getBoardHeight(), null);
    }

    private void drawBricks(Graphics graphics) {
        for (Brick brick : model.getBricks()) {
            drawSprite(graphics, brick, brickImages[brick.getType()]);
            drawHealth(graphics, brick);
        }
    }

    private void drawSprite(Graphics graphics, Sprite sprite, Image image) {
        graphics.drawImage(
                image,
                sprite.getX(),
                sprite.getY(),
                sprite.getWidth(),
                sprite.getHeight(),
                null);
    }

    private void drawHealth(Graphics graphics, Brick brick) {
        // TODO: Implement drawHealth
    }

    private static final class KeyAction extends AbstractAction {

        private final Runnable action;

        private KeyAction(Runnable action) {
            this.action = action;
        }

        @Override
        public void actionPerformed(ActionEvent event) {
            action.run();
        }
    }

    private final class FrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            model.advanceFrame();
            repaint();
        }
    }
}
