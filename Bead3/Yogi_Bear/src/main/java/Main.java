import View.MainFrame;

import javax.swing.*;

/**
 * Application entry point for the Yogi Bear game.
 */
public final class Main {

    /**
     * Launches the Yogi Bear application window.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}