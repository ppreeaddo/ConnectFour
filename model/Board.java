package model;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * The Connect Four game board and all of its rules. It stores the grid of discs and the
 * move count, and it enforces dropping a disc into the lowest open row, finding four in a row,
 * and noticing a full board.
 *
 * REMINDER: nothing in the model package may import javafx.scene.* or javafx.stage.*.
 * javafx.beans.property.* is allowed. The UI builds the scene; the model handles game logic.
 *
 * Row 0 is the TOP row. Row ROWS - 1 is the BOTTOM row, where discs land first.
 */
public class Board {
    // TODO: All of the class attributes are defined for you here. Familiarize yourself with them as they are referenced in the later TODO comments

    /** Number of rows on the board. */
    public static final int ROWS = 6;
    /** Number of columns on the board. */
    public static final int COLS = 7;

    // The grid is a Disc[][] because a cell can only be empty or owned by one of the two
    // players. An enum makes any other value impossible, and the compiler catches typos.
    // With int or String values, a typo like "PLAYER1" or the number 7 would compile and
    // then silently break the win check, so this is better for both safety and readability
    private final Disc[][] grid = new Disc[ROWS][COLS];

    // An IntegerProperty is used instead of a plain int so that a Label in the UI can be
    // bound to it (see movesProperty() below). Read it with moves.get(), change it with moves.set(...).
    private final IntegerProperty moves = new SimpleIntegerProperty(0);

    // true once someone has won or the board is full. dropDisc() is the only place that sets it.
    private boolean gameOver;

    /**
     * Creates an empty board with no moves made and the game not over.
     */
    public Board() {
        // Fill every cell with EMPTY (until we do, every cell is null).
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                // TODO: Set grid[r][c] to be Disc.EMPTY

            }
        }
    }

    /**
     * Drops a disc into a column. The disc falls to the lowest empty row of that column.
     *
     * @param col  the column to drop into (0 to COLS - 1)
     * @param disc the disc to drop (PLAYER_ONE or PLAYER_TWO)
     * @return the row where the disc landed
     * @throws IllegalArgumentException if col is off the board or disc is EMPTY or null
     * @throws IllegalStateException    if the game is already over or the column is full
     */
    public int dropDisc(int col, Disc disc) {
        // Step 1: reject input that can never be valid.
        // TODO: Complete the conditional such that it fires if col is out of bounds (less than zero or greater than or equal to the number of cols on the board)
        //       Replace "true" in the conditional with your logic
        if (true) {
            throw new IllegalArgumentException("Column " + col + " is not on the board.");
        }

        // TODO: Write a conditional such that it fires if disc is null OR disc is empty. This ensures that only a player disc is dropped (which is all that should EVER be dropped)
        //       Replace "true" in the conditional with your logic
        if (true) {
            throw new IllegalArgumentException("Only a player's disc can be dropped.");
        }


        // Step 2: reject moves that are not allowed right now. The UI shows these messages.
        if (gameOver) {
            // TODO: Throw an IllegalStateException with a message like: The game is over. Start a new game to keep playing.

        }
        if (isColumnFull(col)) {
            // TODO: Throw an IllegalStateException with a message like: That column is full. Pick another column.

        }


        // Step 3: If those checks pass, find the LOWEST empty row (count down from the bottom) and place the disc.
        int landingRow = -1; // Will be returned to indicate to the caller where the disc landed. This is mainly used in the ModelTest.
        for (int r = ROWS - 1; r >= 0; r--) {
            // TODO: Complete the conditional to check if grid[r][col] is EMPTY. Replace true with your check
            if (true) {
                // TODO: If grid[r][col] is empty, then the disc can land here. Set grid[r][col] to disc and set landingRow to r. 
                //       Then call break to exit the loop early (so we don't keep making every other row the player's disc as well)
                
            }
        }

        // Step 4: moves is a property, so we cannot write moves++.
        // TODO: Increment moves by 1 using moves.set() and moves.get()
        

        // Step 5: check AFTER placing the disc, because findWinningCells() reads the grid.
        // The move count was already increased in step 4, which isFull() relies on.
        if (!findWinningCells().isEmpty() || isFull()) {
            gameOver = true;
        }

        // Step 6: tell the caller where the disc landed.
        return landingRow;
    }

    /**
     * Looks for four of the same disc in a row (horizontal, vertical, or either diagonal).
     *
     * @return the four winning cells as {row, col} pairs, or an empty list if nobody has won
     */
    public List<int[]> findWinningCells() {
        List<int[]> winningCells = new ArrayList<>();
        // Each pair is {dRow, dCol}: right, down, down-right, down-left.
        // Every line of four has a "first" cell, and from that cell the line goes in one of
        // these four directions. Checking up, left, etc. would only find the same lines again.
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Disc disc = grid[r][c];

                if (disc == Disc.EMPTY) {
                    continue;   // an empty cell cannot start a winning line
                }

                for (int[] direction : directions) {
                    // TODO: Complete the conditional. Replace true with your logic such that it fires if countInDirection called with the current row, column, direction_row, 
                    //       direction_col, and disc is greater than or equal to four
                    if (true) {
                        // Record the first four cells of the line.
                        for (int i = 0; i < 4; i++) {
                            winningCells.add(new int[] {r + i * direction[0], c + i * direction[1]});
                        }
                        return winningCells;
                    }
                }
            }
        }
        return winningCells;   // still empty: nobody has won
    }

    // Counts consecutive discs of one kind, starting at a cell and moving in one direction.
    private int countInDirection(int row, int col, int dRow, int dCol, Disc disc) {
        int count = 0; // How many discs of type disc have been seen
        int r = row;   // The current row position being evaluated
        int c = col;   // The current col position being evaluated

        // TODO: Complete the conditional such that it FIRST checks bounds (that r is between 0 and ROWS and that c is between 0 and COLS)
        //       then checks that grid[r][c] equals disc. You can chain these together with the && operator, but ensure that the bounds
        //       checking occurs first. Replace r < c with your logic. r < c is just a placeholder
        // What this does: While a cell is within bounds (a valid cell) and matches the disc type being evaluated...
        while (r < c) {
            // TODO: Increment count, add dRow to r and dCol to c. Count keeps track of how many discs of this type have been seen, and 
            //       adding dRow and dCol to r and c respectively takes a step in those directions to evaluate the next disc



        }

        return count;
    }

    /**
     * Tells whether every cell of the board is occupied.
     *
     * returns true if no more discs can be dropped anywhere
     */
    public boolean isFull() {
        // One disc is dropped per move and no disc is ever removed, so the board is full
        // exactly when the move count reaches the number of cells.
        // TODO: return true if moves equals the total number of cells on the board. Use moves.get() to get the current number of moves
        //       Replace true with your logic
        return true;
    }

    /**
     * Tells whether a column has no room left.
     *
     * col is the column to check (0 to COLS - 1)
     * 
     * returns true if the column has no empty cells
     */
    public boolean isColumnFull(int col) {
        // Row 0 is the top row. If it is taken, nothing else can be dropped into this column.
        // TODO: Return true if the grid at row zero in this column is NOT Disc.EMPTY. Replace true with your logic
        return true;
    }

    /**
     * Returns the disc in one cell. The UI calls this instead of reading grid directly
     * because grid is private: the UI can look at the board but only the Board can change it.
     *
     * returns EMPTY, PLAYER_ONE, or PLAYER_TWO
     */
    public Disc getDisc(int row, int col) {
        // TODO: Return the value in grid at the requested row and column. Replace null with your logic.
        return null;
    }

    /**
     * Returns the IntegerProperty object itself, which is needed to bind a Label to it.
     *
     * Returns the move counter as a property
     */
    public IntegerProperty movesProperty() {
        // TODO: Return moves. Replace null with your code
        return null;
    }

    /**
     * Returns the current move count as a plain int. Unlike movesProperty(), this is just
     * a number at this moment; it will not update a label on its own.
     *
     */
    public int getMoves() {
        return moves.get();
    }

    /**
     * Tells whether the game has ended.
     *
     * Returns true once someone has won or the board has filled up (a draw)
     */
    public boolean isGameOver() {
        return gameOver;
    }
}
