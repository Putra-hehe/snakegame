package snake;

/**
 * Encapsulates the game logic. The {@code Game} class maintains the
 * current {@link Snake} and {@link Board}, tracks the current direction
 * of movement, the score, and whether the game is over. The {@link #update()}
 * method advances the game by one tick and should be called regularly
 * (e.g., from a timer in the GUI).
 */
public class Game {
    public static final int DIRECTION_NONE = 0;
    public static final int DIRECTION_RIGHT = 1;
    public static final int DIRECTION_LEFT = -1;
    public static final int DIRECTION_UP = 2;
    public static final int DIRECTION_DOWN = -2;

    private Snake snake;
    private Board board;
    private int direction;
    private boolean gameOver;
    private int score;

    /**
     * Creates a new game with the specified board dimensions. The snake
     * starts at the top-left corner and moves to the right by default.
     *
     * @param rows number of rows on the board
     * @param cols number of columns on the board
     */
    public Game(int rows, int cols) {
        Cell initCell = new Cell(0, 0);
        snake = new Snake(initCell);
        board = new Board(rows, cols);
        board.getCells()[0][0] = initCell;
        direction = DIRECTION_RIGHT;
        gameOver = false;
        score = 0;
        // place initial food
        board.generateFood();
    }

    /**
     * Advances the game by one tick. If the direction is none or the game is
     * over, nothing happens. Otherwise, the snake moves one step in the
     * current direction, growing if it eats food. Collision with the border
     * or the snake's body ends the game.
     */
    public void update() {
        if (gameOver || direction == DIRECTION_NONE) {
            return;
        }
        Cell nextCell = getNextCell(snake.getHead());
        // check for collision with walls
        if (nextCell == null) {
            gameOver = true;
            return;
        }
        // check for self collision
        if (snake.checkCrash(nextCell)) {
            gameOver = true;
            return;
        }
        // move the snake
        boolean ateFood = nextCell.getCellType() == CellType.FOOD;
        snake.move(nextCell);
        if (ateFood) {
            snake.grow();
            score += 10;
            // generate new food
            board.generateFood();
        }
    }

    /**
     * Computes the cell into which the snake will move based on the current
     * direction. Returns null if the next position is outside the board.
     *
     * @param current the current head position
     * @return the next cell or null if out of bounds
     */
    private Cell getNextCell(Cell current) {
        int row = current.getRow();
        int col = current.getCol();
        switch (direction) {
            case DIRECTION_RIGHT:
                col++;
                break;
            case DIRECTION_LEFT:
                col--;
                break;
            case DIRECTION_UP:
                row--;
                break;
            case DIRECTION_DOWN:
                row++;
                break;
            default:
                break;
        }
        if (row < 0 || row >= board.getCells().length || col < 0 || col >= board.getCells()[0].length) {
            return null;
        }
        return board.getCells()[row][col];
    }

    public Snake getSnake() {
        return snake;
    }

    public Board getBoard() {
        return board;
    }

    public int getDirection() {
        return direction;
    }

    public void setDirection(int direction) {
        // prevent the snake from reversing directly into itself
        if (this.direction == DIRECTION_RIGHT && direction == DIRECTION_LEFT) return;
        if (this.direction == DIRECTION_LEFT && direction == DIRECTION_RIGHT) return;
        if (this.direction == DIRECTION_UP && direction == DIRECTION_DOWN) return;
        if (this.direction == DIRECTION_DOWN && direction == DIRECTION_UP) return;
        this.direction = direction;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void restart() {
        // reset the game state
        int rows = board.getCells().length;
        int cols = board.getCells()[0].length;
        // clear cells
        for (Cell[] row : board.getCells()) {
            for (Cell cell : row) {
                cell.setCellType(CellType.EMPTY);
            }
        }
        Cell initCell = board.getCells()[0][0];
        initCell.setCellType(CellType.SNAKE_NODE);
        snake = new Snake(initCell);
        direction = DIRECTION_RIGHT;
        gameOver = false;
        score = 0;
        board.generateFood();
    }

    public int getScore() {
        return score;
    }
}