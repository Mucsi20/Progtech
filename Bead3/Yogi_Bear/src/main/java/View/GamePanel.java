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

/**
 * Interactive gameplay panel responsible for asset loading, keyboard bindings,
 * the game loop timer, {@link Graphics2D} rendering, pause handling, and end-game score prompts.
 */
public class GamePanel extends JPanel {
    private static final int LOGICAL_WIDTH = 1920;
    private static final int LOGICAL_HEIGHT = 1080;
    private static final int FRAMES_PER_SECOND = 240;

    private static final Font TIMER_FONT = new Font("Monospaced", Font.BOLD, 28);
    private static final Color VISION_OVERLAY_COLOR = new Color(255, 220, 0, 75);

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
    private boolean endScreenShown = false;

    private boolean yogiLeftInput, yogiRightInput, yogiUpInput, yogiDownInput;

    /**
     * Initializes the game panel, loads sprite textures, binds keyboard controls,
     * and starts the gameplay timer at the requested level.
     *
     * @param frame      parent {@link MainFrame} used for view navigation
     * @param levelIndex zero-based index of the starting level
     */
    public GamePanel(MainFrame frame, int levelIndex) {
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
        pauseMenu = new PauseMenu(this::togglePause, this::goToMainMenu, () -> System.exit(0));

        setLayout(new BorderLayout());
        add(pauseMenu, BorderLayout.CENTER);

        setFocusable(true);
        bindKeys();
        startFrameTimer(FRAMES_PER_SECOND);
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

    private void drawSprite(Graphics2D graphics, Sprite sprite, Image image) {
        graphics.drawImage(
                image,
                sprite.getX(),
                sprite.getY(),
                sprite.getWidth(),
                sprite.getHeight(),
                null);
    }

    private void togglePause() {
        if (model.isLost() || model.isWon()) {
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

    /**
     * Renders the scaled game world, entities, ranger vision overlays, and HUD using {@link Graphics2D}.
     *
     * @param graphics graphics context used for rendering
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2d = (Graphics2D) graphics.create();
        try {
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

            double scaleX = getWidth() / (double) LOGICAL_WIDTH;
            double scaleY = getHeight() / (double) LOGICAL_HEIGHT;
            g2d.scale(scaleX, scaleY);

            drawBackground(g2d);
            drawHeals(g2d);
            drawCoins(g2d);
            drawEnemies(g2d);
            drawWalls(g2d);
            drawYogi(g2d);
            drawUI(g2d);
        } finally {
            g2d.dispose();
        }
    }

    private final class FrameListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {
            model.advanceFrame();
            if (model.isLost()){
                drawEndScreen(false);
            }
            if (model.isWon()){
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

    private void drawBackground(Graphics2D graphics) {
        graphics.drawImage(background, 0, 0, LOGICAL_WIDTH, LOGICAL_HEIGHT, null);
    }

    private void goToMainMenu(){
        frame.setView(new MenuPanel(frame));
    }

    private void updateMovement(){
        int dx = (yogiRightInput ? 1 : 0) - (yogiLeftInput ? 1 : 0);
        int dy = (yogiUpInput ? 1 : 0) - (yogiDownInput ? 1 : 0);
        model.setYogiInput(dx, dy * -1);
    }

    private void drawWalls(Graphics2D graphics){
        for (Wall wall : model.getWalls()){
            if (wall.getType() == Wall.WallType.ROCK){
                drawSprite(graphics, wall, rockImage);
            }
            else{
                drawSprite(graphics, wall, treeImage);
            }
        }
    }

    private void drawEnemies(Graphics2D graphics) {
        for (Enemy enemy : model.getEnemies()) {
            drawEnemyVision(graphics, enemy);
            switch (enemy.getVerticalDirection()) {
                case 1 -> drawSprite(graphics, enemy, enemySouthImage);
                case -1 -> drawSprite(graphics, enemy, enemyNorthImage);
            }
            switch (enemy.getHorizontalDirection()) {
                case 1 -> drawSprite(graphics, enemy, enemyEastImage);
                case -1 -> drawSprite(graphics, enemy, enemyWestImage);
            }
        }
    }

    private void drawEnemyVision(Graphics2D graphics, Enemy enemy) {
        VisionArea visionArea = enemy.getVisionArea(model.getWalls());
        if (visionArea.isEmpty()) {
            return;
        }
        graphics.setColor(VISION_OVERLAY_COLOR);
        graphics.fillRect(
                visionArea.getX(),
                visionArea.getY(),
                visionArea.getWidth(),
                visionArea.getHeight());
    }

    private void drawYogi(Graphics2D graphics){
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

    private void drawCoins(Graphics2D graphics){
        for (Coin coin : model.getCoins()){
            if (!coin.isGathered()){
                drawSprite(graphics, coin, coinImage);
            }
        }
    }

    private void drawHeals(Graphics2D graphics){
        for (Heal heal : model.getHeals()){
            if (!heal.isGathered()){
                drawSprite(graphics, heal, heartImage);
            }
        }
    }

    private void drawEndScreen(boolean victory) {
        if (endScreenShown) {
            return;
        }
        endScreenShown = true;
        frameTimer.stop();
        if (!model.isPaused()) {
            model.togglePaused();
        }
        repaint();

        SwingUtilities.invokeLater(() -> {
            promptAndSaveScore(victory);
            showEndGameOverlay(victory);
        });
    }

    private void promptAndSaveScore(boolean victory) {
        String title = victory ? "Victory!" : "Game Over";
        String message = "Enter your name to save your score:";

        while (true) {
            String input = JOptionPane.showInputDialog(this, message, title, JOptionPane.PLAIN_MESSAGE);
            if (input == null) {
                return;
            }
            String trimmedName = input.trim();
            if (!trimmedName.isEmpty()) {
                model.saveScore(trimmedName);
                return;
            }
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a non-empty player name.",
                    "Invalid Name",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void showEndGameOverlay(boolean victory) {
        endGamePanel = new EndGamePanel(victory, model.getScore(), this::goToMainMenu, () -> System.exit(0));
        remove(pauseMenu);
        add(endGamePanel, BorderLayout.CENTER);
        endGamePanel.setVisible(true);
        revalidate();
        repaint();
    }

    private void drawUI(Graphics2D graphics){
        graphics.drawImage(uiImage,0, 1024, LOGICAL_WIDTH,56, null);
        drawHearts(graphics, model.getHealthPoints());
        drawTimer(graphics);
        drawCoinCount(graphics);
        drawLevelIndex(graphics);
    }

    private void drawHearts(Graphics2D graphics, int healthPoints){
        for (int i = 0; i < healthPoints; i++){
            int xPos = 495 + i * 53;
            graphics.drawImage(heartImage, xPos, 1031, 44, 41, null);
        }
    }

    private void drawTimer(Graphics2D graphics) {
        String timeText = model.getFormattedTime();
        int xPos = LOGICAL_WIDTH/2 - 20;
        int yPos = LOGICAL_HEIGHT - 20;

        graphics.setFont(TIMER_FONT);
        FontMetrics fm = graphics.getFontMetrics();
        int drawX = xPos - fm.stringWidth(timeText);
        graphics.setColor(Color.WHITE);
        graphics.drawString(timeText, drawX, yPos);
    }

    private void drawCoinCount(Graphics2D graphics){
        String countText = String.valueOf(model.getCollectedCoins());
        int xPos = 1260;
        int yPos = LOGICAL_HEIGHT - 20;
        graphics.setFont(TIMER_FONT);
        FontMetrics fm = graphics.getFontMetrics();
        int drawX = xPos - fm.stringWidth(countText);
        graphics.setColor(Color.WHITE);
        graphics.drawString(countText, drawX, yPos);
    }

    private void drawLevelIndex(Graphics2D graphics){
        String levelIndex = "Level " + (model.getLevelIndex()+1);
        int xPos = 20;
        int yPos = LOGICAL_HEIGHT - 20;
        graphics.setFont(TIMER_FONT);
        graphics.setColor(Color.WHITE);
        graphics.drawString(levelIndex, xPos, yPos);
    }

    /**
     * Stops the active game loop timer if it is running.
     */
    void stopGame() {
        if (frameTimer != null) {
            frameTimer.stop();
        }
    }
}