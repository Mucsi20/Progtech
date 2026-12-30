package View;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window managing screen transitions and the top menu bar.
 */
public class MainFrame extends JFrame {
    private static final int DEFAULT_WIDTH = 1920;
    private static final int DEFAULT_HEIGHT = 1080;
    private static final int FIRST_LEVEL_INDEX = 0;

    private JPanel currentView;

    /**
     * Initializes the fullscreen window, attaches the menu bar, and opens the main menu.
     */
    public MainFrame() {
        super("Yogi Bear");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        setResizable(false);
        setUndecorated(true);
        setJMenuBar(createMenuBar());
        pack();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);

        setView(new MenuPanel(this));
    }

    /**
     * Replaces the active panel in the window, stopping any running game loop beforehand.
     *
     * @param view the new panel to display
     */
    public void setView(JPanel view) {
        if (currentView instanceof GamePanel gamePanel) {
            gamePanel.stopGame();
        }
        if (currentView != null) {
            remove(currentView);
        }
        currentView = view;
        add(view);
        revalidate();
        repaint();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(createGameMenu());
        menuBar.add(createHighScoresMenu());
        return menuBar;
    }

    private JMenu createGameMenu() {
        JMenu gameMenu = new JMenu("Game");

        JMenuItem newGameItem = new JMenuItem("New Game");
        newGameItem.addActionListener(event -> setView(new GamePanel(this, FIRST_LEVEL_INDEX)));

        JMenuItem selectLevelItem = new JMenuItem("Select Level");
        selectLevelItem.addActionListener(event -> setView(new LevelPanel(this)));

        JMenuItem mainMenuItem = new JMenuItem("Main Menu");
        mainMenuItem.addActionListener(event -> setView(new MenuPanel(this)));

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(event -> System.exit(0));

        gameMenu.add(newGameItem);
        gameMenu.add(selectLevelItem);
        gameMenu.add(mainMenuItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);
        return gameMenu;
    }

    private JMenu createHighScoresMenu() {
        JMenu scoresMenu = new JMenu("High Scores");

        JMenuItem topScoresItem = new JMenuItem("Top 10");
        topScoresItem.addActionListener(event -> setView(new HistoryPanel(this)));

        scoresMenu.add(topScoresItem);
        return scoresMenu;
    }
}