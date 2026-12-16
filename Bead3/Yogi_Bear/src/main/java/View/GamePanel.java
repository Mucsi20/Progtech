package View;

import Model.GameModel;
import Model.Sprite;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel {
    private static final String BACKGROUND_PATH = "resorces/images/Background.jpg";
    private static final String YOGI_PATH = "resorces/images/Yogi.png";
    private static final String ENEMY_PATH = "resorces/images/Enemy.png";
    private static final String COIN_PATH = "resorces/images/Coin.png";
    private static final String ROCK_PATH = "resorces/images/Rock.png";
    private static final String TREE_PATH = "resorces/images/Tree.png";

    private final Image background;
    private final Image yogiImage;
    private final Image enemyImage;
    private final Image coinImage;
    private final Image rockImage;
    private final Image treeImage;

    private final GameModel model;

    public GamePanel(MainFrame frame, int levelIndex) {
        background = loadImage(BACKGROUND_PATH);
        yogiImage = loadImage(YOGI_PATH);
        enemyImage = loadImage(ENEMY_PATH);
        coinImage = loadImage(COIN_PATH);
        rockImage = loadImage(ROCK_PATH);
        treeImage = loadImage(TREE_PATH);
        this.model = new GameModel(levelIndex);

        setFocusable(true);
        bindKeys();
        startFrameTimer(60);
    }
    private Image loadImage(String path) {
        return new ImageIcon(path).getImage();
    }

    private void bindKeys() {
        bind("LEFT", () -> model.setYogiHorizontal(-1));
        bind("RIGHT", () -> model.setYogiHorizontal(1));
        bind("DOWN", () -> model.setYogiVertical(-1));
        bind("UP", () -> model.setYogiVertical(1));
        bind("ESCAPE", () -> model.togglePaused());
    }

    private void bind(String keyStroke, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyStroke), keyStroke);
        getActionMap().put(keyStroke, new KeyAction(action));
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
            //model.advanceFrame();
            repaint();
        }
    }
    private void startFrameTimer(int framesPerSecond) {
        int millisecondsPerFrame = 1000 / framesPerSecond;
        Timer timer = new Timer(millisecondsPerFrame, new FrameListener());
        timer.start();
    }
}
