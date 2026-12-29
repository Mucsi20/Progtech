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
    private static final Font TIMER_FONT = new Font("Monospaced", Font.BOLD, 28);
    private static final String BACKGROUND_PATH = "/images/Background.jpg";
    private static final String YOGI_FOLDER = "/images/yogi/";
    private static final String ENEMY_FOLDER = "/images/patrol/";
    private static final String COIN_PATH = "/images/Coin.png";
    private static final String ROCK_PATH = "/images/Rock.png";
    private static final String TREE_PATH = "/images/Tree.png";
    private static final String UI_PATH = "/images/Footer.png";
    private static final String HEART_PATH = "/images/Heart.png";

    private final BufferedImage background;
    private final BufferedImage yogiSouthImage;
    private final BufferedImage yogiSouthEastImage;
    private final BufferedImage yogiEastImage;
    private final BufferedImage yogiNorthEastImage;
    private final BufferedImage yogiNorthImage;
    private final BufferedImage yogiWestImage;
    private final BufferedImage yogiSouthWestImage;
    private final BufferedImage yogiNorthWestImage;
    private final BufferedImage enemySouthImage;
    private final BufferedImage enemyEastImage;
    private final BufferedImage enemyNorthImage;
    private final BufferedImage enemyWestImage;
    private final BufferedImage coinImage;
    private final BufferedImage rockImage;
    private final BufferedImage treeImage;
    private final BufferedImage uiImage;
    private final BufferedImage heartImage;

    private Timer frameTimer;
    private final GameModel model;
    private final PauseMenu pauseMenu;
    private EndGamePanel endGamePanel;
    private final MainFrame frame;
    private final String name;

    private boolean yogiLeftInput, yogiRightInput, yogiUpInput, yogiDownInput;

    public GamePanel(MainFrame frame, int levelIndex, String name) {
        background = loadImage(BACKGROUND_PATH);
        yogiSouthImage = loadImage(YOGI_FOLDER + "South.png");
        yogiSouthEastImage = loadImage(YOGI_FOLDER + "SouthEast.png");
        yogiEastImage = loadImage(YOGI_FOLDER + "East.png");
        yogiNorthEastImage = loadImage(YOGI_FOLDER + "NorthEast.png");
        yogiNorthImage = loadImage(YOGI_FOLDER + "North.png");
        yogiWestImage = loadImage(YOGI_FOLDER + "West.png");
        yogiSouthWestImage = loadImage(YOGI_FOLDER + "SouthWest.png");
        yogiNorthWestImage = loadImage(YOGI_FOLDER + "NorthWest.png");
        enemySouthImage = loadImage(ENEMY_FOLDER + "South.png");
        enemyEastImage = loadImage(ENEMY_FOLDER + "East.png");
        enemyNorthImage = loadImage(ENEMY_FOLDER + "North.png");
        enemyWestImage = loadImage(ENEMY_FOLDER + "West.png");
        coinImage = loadImage(COIN_PATH);
        rockImage = loadImage(ROCK_PATH);
        treeImage = loadImage(TREE_PATH);
        uiImage = loadImage(UI_PATH);
        heartImage = loadImage(HEART_PATH);

        this.frame = frame;
        this.model = new GameModel(levelIndex);
        this.name = name;
        pauseMenu = new PauseMenu(this::togglePause, this::goToMainMenu, () -> System.exit(0));

        setLayout(new BorderLayout());
        add(pauseMenu, BorderLayout.CENTER);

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
        if (model.lost || model.won) {
            return;
        }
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
        drawHeals(graphics);
        drawCoins(graphics);
        drawEnemies(graphics);
        drawWalls(graphics);
        drawYogi(graphics);
        drawUI(graphics);

    }

    private final class FrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            model.advanceFrame();
            if (model.lost){
                drawEndScreen(false);
            }
            if (model.won){
                drawEndScreen(true);
            }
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
            switch (enemy.getVertical_direction()){
                case 1 -> drawSprite(graphics, enemy, enemySouthImage);
                case -1 -> drawSprite(graphics, enemy, enemyNorthImage);
            }
            switch (enemy.getHorizontal_direction()){
                case 1 -> drawSprite(graphics, enemy, enemyEastImage);
                case -1 -> drawSprite(graphics, enemy, enemyWestImage);
            }
        }
    }

    private void drawYogi(Graphics graphics){
        BufferedImage directionImage = yogiSouthImage;
        Yogi yogi = model.getYogi();

        if (yogiDownInput){
            if (yogiLeftInput){directionImage = yogiSouthWestImage;}
            else if(yogiRightInput){directionImage = yogiSouthEastImage;}
        }
        else if (yogiUpInput){
            if (yogiLeftInput){directionImage = yogiNorthWestImage;}
            else if(yogiRightInput){directionImage = yogiNorthEastImage;}
            else{directionImage = yogiNorthImage;}
        }
        else if (yogiRightInput){directionImage = yogiEastImage;}
        else if (yogiLeftInput){directionImage = yogiWestImage;}

        graphics.drawImage(directionImage, yogi.getX()-7, yogi.getY()-7, yogi.getWidth()+14, yogi.getHeight()+14, null);
    }

    private void drawCoins(Graphics graphics){
        for (Coin coin : model.getCoins()){
            if (!coin.isGathered()){
                drawSprite(graphics, coin, coinImage);
            }
        }
    }

    private void drawHeals(Graphics graphics){
        for (Heal heal : model.getHeals()){
            if (!heal.isGathered()){
                drawSprite(graphics, heal, heartImage);
            }
        }
    }

    public void drawEndScreen(boolean victory){
        if (endGamePanel != null) {
            return;
        }
        frameTimer.stop();
        if (!model.isPaused()) {
            model.togglePaused();
        }

        Score score = new Score(model.getCollectedCoins(), model.getFormattedTime(), name, model.getLevelIndex()+1);
        endGamePanel = new EndGamePanel(victory, score, this::goToMainMenu, () -> System.exit(0));
        remove(pauseMenu);
        add(endGamePanel, BorderLayout.CENTER);
        endGamePanel.setVisible(true);
        revalidate();
        repaint();
    }

    private void drawUI(Graphics graphics){
        graphics.drawImage(uiImage,0, 1024, 1920,56, null);
        drawHearts(graphics, model.getHp());
        drawTimer(graphics);
        drawCoinCount(graphics);
        drawLevelIndex(graphics);
    }

    private void drawHearts(Graphics graphics, int hp){
        for (int i = 0; i < hp; i++){
            int xPos = 495 + i * 53;
            graphics.drawImage(heartImage, xPos, 1031, 44, 41, null);
        }
    }

    private void drawTimer(Graphics graphics) {
        String timeText = model.getFormattedTime();
        int xPos = 1920/2 - 20;
        int yPos = 1080 - 20;

        graphics.setFont(TIMER_FONT);
        FontMetrics fm = graphics.getFontMetrics();
        int drawX = xPos - fm.stringWidth(timeText);
        graphics.setColor(Color.WHITE);
        graphics.drawString(timeText, drawX, yPos);
    }

    private void drawCoinCount(Graphics graphics){
        String countText = String.valueOf(model.getCollectedCoins());
        int xPos = 1260;
        int yPos = 1080 - 20;
        graphics.setFont(TIMER_FONT);
        FontMetrics fm = graphics.getFontMetrics();
        int drawX = xPos - fm.stringWidth(countText);
        graphics.setColor(Color.WHITE);
        graphics.drawString(countText, drawX, yPos);
    }

    private void drawLevelIndex(Graphics graphics){
        String levelIndex = "Level " + (model.getLevelIndex()+1);
        int xPos = 20;
        int yPos = 1080 - 20;
        graphics.setFont(TIMER_FONT);
        graphics.setColor(Color.WHITE);
        graphics.drawString(levelIndex, xPos, yPos);
    }
}
