package arkanoid;

import arkanoid.model.ArkanoidModel;
import arkanoid.model.Size;
import arkanoid.view.ArkanoidGUI;
import javax.swing.SwingUtilities;

public final class Arkanoid {

    private static final int BOARD_WIDTH = 800;
    private static final int BOARD_HEIGHT = 600;
    private static final int FRAMES_PER_SECOND = 240;

    public static void main(String[] args) {
        ArkanoidModel model = new ArkanoidModel(new Size(BOARD_WIDTH, BOARD_HEIGHT));
        SwingUtilities.invokeLater(() -> new ArkanoidGUI(model, FRAMES_PER_SECOND));
    }
}
