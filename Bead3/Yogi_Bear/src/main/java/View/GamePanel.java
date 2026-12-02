package View;

import Model.GameModel;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private GameModel model;
    public GamePanel(GameModel model, int framesPerSecond) {
        this.model = model;
        setFocusable(true);
        bindKeys();
        startFrameTimer(framesPerSecond);
    }
    private Image loadImage(String path) {
        return new ImageIcon(path).getImage();
    }

    private void bindKeys() {
        bind("LEFT", () -> model.movePaddleLeft());
        bind("RIGHT", () -> model.movePaddleRight());
        bind("DOWN", () -> model.stopPaddle());
        bind("UP", () -> model.stopPaddle());
        bind("ESCAPE", () -> model.togglePaused());
    }

    private void bind(String keyStroke, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyStroke), keyStroke);
        getActionMap().put(keyStroke, new KeyAction(action));
    }
}
