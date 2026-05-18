package snake;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * A Swing panel that visualizes and controls the Snake game. It uses a
 * {@link Timer} to advance the game at a fixed interval and listens for
 * keyboard input to change the snake's direction. The panel draws the
 * game board, the snake, food, score, and game over overlay.
 */
public class GamePanel extends JPanel implements ActionListener {
    private static final long serialVersionUID = 1L;
    private final int cellSize = 20; // size of each cell in pixels
    private final Game game;
    private final Timer timer;

    /**
     * Creates a GamePanel for a snake game with the given board dimensions
     * and timer delay.
     *
     * @param rows number of rows on the board
     * @param cols number of columns on the board
     * @param delay milliseconds between game updates
     */
    public GamePanel(int rows, int cols, int delay) {
        this.game = new Game(rows, cols);
        int width = cols * cellSize;
        int height = rows * cellSize;
        setPreferredSize(new Dimension(width, height));
        setBackground(new Color(25, 25, 25));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                switch (key) {
                    case KeyEvent.VK_LEFT:
                        game.setDirection(Game.DIRECTION_LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        game.setDirection(Game.DIRECTION_RIGHT);
                        break;
                    case KeyEvent.VK_UP:
                        game.setDirection(Game.DIRECTION_UP);
                        break;
                    case KeyEvent.VK_DOWN:
                        game.setDirection(Game.DIRECTION_DOWN);
                        break;
                    case KeyEvent.VK_R:
                        if (game.isGameOver()) {
                            game.restart();
                        }
                        break;
                    default:
                        break;
                }
            }
        });
        timer = new Timer(delay, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        game.update();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Cell[][] cells = game.getBoard().getCells();
        // draw grid elements
        for (int r = 0; r < cells.length; r++) {
            for (int c = 0; c < cells[0].length; c++) {
                Cell cell = cells[r][c];
                int x = c * cellSize;
                int y = r * cellSize;
                if (cell.getCellType() == CellType.SNAKE_NODE) {
                    // draw snake head brighter
                    if (cell == game.getSnake().getHead()) {
                        g.setColor(new Color(0x6FFFB0));
                    } else {
                        g.setColor(new Color(0x3CA374));
                    }
                    g.fillRoundRect(x, y, cellSize, cellSize, 6, 6);
                } else if (cell.getCellType() == CellType.FOOD) {
                    g.setColor(new Color(0xE85D75));
                    g.fillOval(x + 2, y + 2, cellSize - 4, cellSize - 4);
                }
                // optionally draw a subtle grid
                // g.setColor(new Color(40, 40, 40));
                // g.drawRect(x, y, cellSize, cellSize);
            }
        }
        // draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        String scoreText = "Score: " + game.getScore();
        g.drawString(scoreText, 10, 20);
        // show instructions when game over
        if (game.isGameOver()) {
            g.setColor(new Color(255, 255, 255, 200));
            g.setFont(new Font("SansSerif", Font.BOLD, 32));
            String msg = "Game Over";
            FontMetrics fm = g.getFontMetrics();
            int msgWidth = fm.stringWidth(msg);
            int msgHeight = fm.getHeight();
            int panelWidth = getWidth();
            int panelHeight = getHeight();
            g.drawString(msg, (panelWidth - msgWidth) / 2, panelHeight / 2);
            g.setFont(new Font("SansSerif", Font.PLAIN, 16));
            String restart = "Press R to Restart";
            int restartWidth = g.getFontMetrics().stringWidth(restart);
            g.drawString(restart, (panelWidth - restartWidth) / 2, panelHeight / 2 + msgHeight);
        }
    }
}