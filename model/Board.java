package model;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Board {

    public static final int ROWS = 6;

    public static final int COLS = 7;

    private final Disc[][] grid = new Disc[ROWS][COLS];

    private final IntegerProperty moves = new SimpleIntegerProperty(0);

    private boolean gameOver;

    public Board() {

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c] = Disc.EMPTY;

            }
        }
    }

    /**
     * Drops a disc into a column. The disc falls to the lowest empty row of that
     * column.
     *
     * @param col  the column to drop into (0 to COLS - 1)
     * @param disc the disc to drop (PLAYER_ONE or PLAYER_TWO)
     * @return the row where the disc landed
     * @throws IllegalArgumentException if col is off the board or disc is EMPTY or
     *                                  null
     * @throws IllegalStateException    if the game is already over or the column is
     *                                  full
     */
    public int dropDisc(int col, Disc disc) {

        if (col < 0 || col >= COLS) {
            throw new IllegalArgumentException("Column " + col + " is not on the board.");
        }

        if (disc == null || disc == Disc.EMPTY) {
            throw new IllegalArgumentException("Only a player's disc can be dropped.");
        }

        if (gameOver) {
            throw new IllegalStateException("The game is over. Start a new game to keep playing.");
        }
        if (isColumnFull(col)) {
            throw new IllegalStateException("That column is full. Pick another column.");
        }

        int landingRow = -1;
        for (int r = ROWS - 1; r >= 0; r--) {
            if (grid[r][col] == Disc.EMPTY) {
                grid[r][col] = disc;
                landingRow = r;
                break;
            }
        }

        moves.set(moves.get() + 1);

        if (!findWinningCells().isEmpty() || isFull()) {
            gameOver = true;
        }

        return landingRow;
    }

    /**
     * Finds one winning set of four connected discs.
     *
     * @return a list of the four winning cell coordinates, or an empty list if no
     *         winning set exists
     */
    public List<int[]> findWinningCells() {
        List<int[]> winningCells = new ArrayList<>();

        int[][] directions = { { 0, 1 }, { 1, 0 }, { 1, 1 }, { 1, -1 } };

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Disc disc = grid[r][c];

                if (disc == Disc.EMPTY) {
                    continue;
                }

                for (int[] direction : directions) {
                    if (countInDirection(r, c, direction[0], direction[1], disc) >= 4) {

                        for (int i = 0; i < 4; i++) {
                            winningCells.add(new int[] { r + i * direction[0], c + i * direction[1] });
                        }
                        return winningCells;
                    }
                }
            }
        }
        return winningCells;
    }

    private int countInDirection(int row, int col, int dRow, int dCol, Disc disc) {
        int count = 0;
        int r = row;
        int c = col;

        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && grid[r][c] == disc) {
            count++;
            r += dRow;
            c += dCol;
        }

        return count;
    }

    public boolean isFull() {

        return moves.get() == ROWS * COLS;
    }

    public boolean isColumnFull(int col) {

        return grid[0][col] != Disc.EMPTY;
    }

    public Disc getDisc(int row, int col) {
        return grid[row][col];
    }

    public IntegerProperty movesProperty() {
        return moves;
    }

    public int getMoves() {
        return moves.get();
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
