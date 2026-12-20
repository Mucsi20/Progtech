package View;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame{
    private JPanel currentView;

    public MainFrame() {
        super("Yogi Bear");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setPreferredSize(new Dimension(1920,1080));
        this.setResizable(false);
        this.setUndecorated(true);
        this.pack();
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setVisible(true);

        setView(new MenuPanel(this));
    }
    /**
     * Replaces the currently displayed panel in the window with a new view.
     *
     * @param view the {@link JPanel} to display
     */
    public void setView(JPanel view){
        if (currentView != null){
            this.remove(currentView);
        }
        currentView = view;
        this.add(view);
        this.revalidate();
        this.repaint();
    }
}
