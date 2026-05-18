package snake;

/**
 * Enum to represent different types of cells on the game board.
 * A cell can be empty, contain food, or be part of the snake's body.
 */
public enum CellType {
    /** An empty cell with nothing on it. */
    EMPTY,
    /** A cell containing food that the snake can eat. */
    FOOD,
    /** A cell that is occupied by a segment of the snake. */
    SNAKE_NODE;
}