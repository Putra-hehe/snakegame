package snake;

import java.util.Random;

/**
 * Represents the game board. The board is a 2D array of {@link Cell} objects.
 * It is responsible for generating food at random empty positions.
 */
public class Board {
    private final int rowCount;
    private final int colCount;
    private final Cell[][] cells;
    private final Random random;

    /**
     * Creates a board with the specified number of rows and columns.
     *
     * @param rows number of rows
     * @param cols number of columns
     */
    public Board(int rows, int cols) {
        this.rowCount = rows;
        this.colCount = cols;
        this.cells = new Cell[rows][cols];
        this.random = new Random();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    /**
     * Returns the 2D array of cells.
     *
     * @return the board's cells
     */
    public Cell[][] getCells() {
        return cells;
    }

    /**
     * Generates food at a random position on the board. If the randomly
     * selected cell is part of the snake, it tries again until it finds
     * an empty cell. Mark the chosen cell as {@link CellType#FOOD}.
     */
    public void generateFood() {
        while (true) {
            int r = random.nextInt(rowCount);
            int c = random.nextInt(colCount);
            Cell cell = cells[r][c];
            if (cell.getCellType() == CellType.EMPTY) {
                cell.setCellType(CellType.FOOD);
                break;
            }
        }
    }
}