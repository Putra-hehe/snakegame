package snake;

/**
 * Represents a single cell on the game board.
 * Each cell knows its row and column position and the current type
 * (empty, food, or part of the snake).
 */
public class Cell {
    private final int row;
    private final int col;
    private CellType cellType;

    /**
     * Constructs a cell at the given row and column with type EMPTY.
     *
     * @param row row index on the board
     * @param col column index on the board
     */
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.cellType = CellType.EMPTY;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
    }
}