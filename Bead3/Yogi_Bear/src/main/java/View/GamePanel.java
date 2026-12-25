package View;

import Model.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class GamePanel extends JPanel {
    private static final String BACKGROUND_PATH = "/images/Background.jpg";
    private static final String YOGI_PATH = "/images/Yogi.png";
    private static final String ENEMY_PATH = "/images/Enemy.png";
    private static final String COIN_PATH = "/images/Coin.png";
    private static final String ROCK_PATH = "/images/Rock.png";
    private static final String TREE_PATH = "/images/Tree.png";

    private final BufferedImage background;
    private final BufferedImage yogiImage;
    private final BufferedImage enemyImage;
    private final BufferedImage coinImage;
    private final BufferedImage rockImage;
    private final BufferedImage treeImage;

    private Timer frameTimer;
    private final GameModel model;
    private final PauseMenu pauseMenu;
    private EndGamePanel endGamePanel;
    private final MainFrame frame;
    private final int levelIndex;

    private boolean yogiLeftInput, yogiRightInput, yogiUpInput, yogiDownInput;

    public GamePanel(MainFrame frame, int levelIndex) {
        this.frame = frame;
        this.levelIndex = levelIndex;
        this.model = new GameModel(levelIndex);
        pauseMenu = new PauseMenu(this::togglePause, this::goToMainMenu, () -> System.exit(0));

        setLayout(new BorderLayout());
        add(pauseMenu, BorderLayout.CENTER);

        background = loadImage(BACKGROUND_PATH);
        yogiImage = loadImage(YOGI_PATH);
        enemyImage = loadImage(ENEMY_PATH);
        coinImage = loadImage(COIN_PATH);
        rockImage = loadImage(ROCK_PATH);
        treeImage = loadImage(TREE_PATH);

        setFocusable(true);
        bindKeys();
        startFrameTimer(240);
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

    private void bindKeys() {
        bind("LEFT", () -> {yogiLeftInput = true; updateMovement();});
        bind("released LEFT", () -> {yogiLeftInput = false; updateMovement();});
        bind("RIGHT", () -> {yogiRightInput = true; updateMovement();});
        bind("released RIGHT", () -> {yogiRightInput = false; updateMovement();});
        bind("DOWN", () -> {yogiDownInput = true; updateMovement();});
        bind("released DOWN", () -> {yogiDownInput = false; updateMovement();});
        bind("UP", () -> {yogiUpInput = true; updateMovement();});
        bind("released UP", () -> {yogiUpInput = false; updateMovement();});
        bind("ESCAPE", this::togglePause);
    }

    private void bind(String keyStroke, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyStroke), keyStroke);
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

    private void togglePause() {
        model.togglePaused();
        boolean paused = model.isPaused();

        if (paused) {
            frameTimer.stop();
        } else {
            frameTimer.start();
            requestFocusInWindow();
        }

        pauseMenu.setVisible(paused);
        revalidate();
        repaint();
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

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        drawBackground(graphics);
        drawEnemies(graphics);
        drawCoins(graphics);
        drawWalls(graphics);
        drawSprite(graphics, model.getYogi(), yogiImage);
        drawUI(graphics, model.getYogi().getHp(), coinImage);
    }

    private final class FrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            model.advanceFrame();
            repaint();
        }
    }

    private void startFrameTimer(int framesPerSecond) {
        int millisecondsPerFrame = 1000 / framesPerSecond;
        frameTimer = new Timer(millisecondsPerFrame, new FrameListener());
        frameTimer.start();
    }

    private void drawBackground(Graphics graphics) {
        graphics.drawImage(background, 0, 0, 1920, 1080, null);
    }

    private void goToMainMenu(){
        frame.setView(new MenuPanel(frame));
    }

    private void updateMovement(){
        int dx = (yogiRightInput ? 1 : 0) - (yogiLeftInput ? 1 : 0);
        int dy = (yogiUpInput ? 1 : 0) - (yogiDownInput ? 1 : 0);
        model.setYogiInput(dx, dy * -1);
    }

    private void drawWalls(Graphics graphics){
        for (Wall wall : model.getWalls()){
            if (wall.type == Wall.WallType.rock){
                drawSprite(graphics, wall, rockImage);
            }
            else{
                drawSprite(graphics, wall, treeImage);
            }
        }
    }

    private void drawEnemies(Graphics graphics){
        for (Enemy enemy : model.getEnemies()){
            drawSprite(graphics, enemy, enemyImage);
        }
    }

    private void drawCoins(Graphics graphics){
        for (Coin coin : model.getCoins()){
            if (!coin.isGathered()){
                drawSprite(graphics, coin, coinImage);
            }
        }
    }

    public void drawEndScreen(){
        //endGamePanel = new EndGamePanel();
    }

    private void drawUI(){
        //asd
    }
}
