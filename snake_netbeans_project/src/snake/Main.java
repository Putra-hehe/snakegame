package snake;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Launches the Snake game by creating a window and adding the {@link GamePanel}.
 * This class contains the {@code main} method.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int rows = 30; // board size, adjust as needed
            int cols = 30;
            int delay = 100; // milliseconds between updates
            GamePanel panel = new GamePanel(rows, cols, delay);
            JFrame frame = new JFrame("Modern Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}