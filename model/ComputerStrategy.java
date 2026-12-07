package model;

import java.util.ArrayList;
import java.util.Random;

/**
 * Decides which column the computer plays. This is its own class so that the rule for
 * choosing a column can be swapped out without touching Board or the UI. For example,
 * a "smarter computer" would only need to change chooseColumn.
 */
public class ComputerStrategy {
    private final Random rng;

    /**
     * Creates a strategy that uses the given random number generator.
     * The Random is passed in (instead of being created here) so a test can supply
     * a Random with a fixed seed and get the same "random" choices every run.
     *
     * @param rng the source of randomness
     */
    public ComputerStrategy(Random rng) {
        this.rng = rng;
    }

    /**
     * Picks a random column that still has room.
     *
     * board is passed in. It is the current board of the game (only read, never changed)
     * 
     * The method returns a column number from 0 to Board.COLS - 1 that is not full
     * and throws IllegalStateException if every column is full
     */
    public int chooseColumn(Board board) {
        // Step 1: collect every column that still has room.
        ArrayList<Integer> legalColumns = new ArrayList<>();
        
        for (int col = 0; col < Board.COLS; col++) {
            if (!board.isColumnFull(col)){
                legalColumns.add(col);
            }

        }

        if (legalColumns.isEmpty()) {
            throw new IllegalStateException("The board is full");

        }

        int index = rng.nextInt(legalColumns.size());

        // Returns the legalColumn at that random index
        return legalColumns.get(index);
    }
}
