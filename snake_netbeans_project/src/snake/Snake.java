package snake;

import java.util.LinkedList;

/**
 * Represents the snake in the game. The snake's body is stored as a
 * {@link LinkedList} of {@link Cell} objects. The head of the snake is
 * the first element in the list. Methods are provided to move the snake
 * forward, grow its length when eating food, and check for collisions
 * with itself.
 */
public class Snake {
    private LinkedList<Cell> body;
    private Cell head;
    /**
     * The most recently removed tail segment. When the snake eats food,
     * this cell will be reattached to effectively grow the snake.
     */
    private Cell removedTail;

    /**
     * Initializes the snake with its head at the given initial cell.
     *
     * @param initPos the starting cell for the snake's head
     */
    public Snake(Cell initPos) {
        body = new LinkedList<>();
        head = initPos;
        head.setCellType(CellType.SNAKE_NODE);
        body.add(head);
    }

    /**
     * Returns the current head cell of the snake.
     *
     * @return the head cell
     */
    public Cell getHead() {
        return head;
    }

    /**
     * Returns the list of cells representing the snake's body. The first
     * element is the head.
     *
     * @return the snake body list
     */
    public LinkedList<Cell> getBody() {
        return body;
    }

    /**
     * Moves the snake into the next cell. The new head becomes the provided
     * cell and the tail segment is removed unless the snake just ate
     * food (in which case the tail is not removed). This method assumes
     * that the caller has already checked for game over conditions.
     *
     * @param nextCell the cell into which the snake should move
     */
    public void move(Cell nextCell) {
        // remove the current tail and store it for possible growth
        removedTail = body.removeLast();
        removedTail.setCellType(CellType.EMPTY);

        // update the head reference and add new head to the front of the list
        head = nextCell;
        head.setCellType(CellType.SNAKE_NODE);
        body.addFirst(head);
    }

    /**
     * Grows the snake by re-adding the last removed tail segment. This method
     * should be called after {@link #move(Cell)} when the snake eats food.
     */
    public void grow() {
        if (removedTail != null) {
            // Reattach the last removed tail and mark it as part of the snake
            removedTail.setCellType(CellType.SNAKE_NODE);
            body.addLast(removedTail);
            removedTail = null;
        }
    }

    /**
     * Checks if moving into the given cell would result in a collision with
     * the snake's own body.
     *
     * @param nextCell the cell the snake is attempting to enter
     * @return true if the snake would collide with itself
     */
    public boolean checkCrash(Cell nextCell) {
        for (Cell cell : body) {
            if (cell == nextCell) {
                return true;
            }
        }
        return false;
    }
}