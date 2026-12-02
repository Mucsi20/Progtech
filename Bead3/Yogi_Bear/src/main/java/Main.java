import javax.swing.SwingUtilities;

public final class Main {

    private static final int FRAMES_PER_SECOND = 240;

    public static void main(String[] args) {
        ArkanoidModel model = new ArkanoidModel(new Size(BOARD_WIDTH, BOARD_HEIGHT));
        SwingUtilities.invokeLater(() -> new ArkanoidGUI(model, FRAMES_PER_SECOND));
    }
}
