package model;

import java.util.Random;

/**
 * A console test for the model. It opens no window, which proves the model can be used
 * without JavaFX scenes. Don't change anything in here, unless it's to match method calls
 * to methods you've named differently. You can use this to ensure that your game logic 
 * functions correctly.
 */
public class ModelTest {
    private static int failures = 0;

    public static void main(String[] args) {
        testVerticalWin();
        testHorizontalWin();
        testBothDiagonals();
        testFullColumnThrows();
        testMoveAfterGameOverThrows();
        testBadColumnThrows();
        testDraw();
        testComputerOnlyPicksLegalColumns();
        System.out.println(failures == 0 ? "ALL TESTS PASSED" : failures + " TEST(S) FAILED");
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) {
            failures++;
        }
    }

    private static boolean throwsState(Board b, int col, Disc d) {
        try {
            b.dropDisc(col, d);
            return false;
        } catch (IllegalStateException e) {
            return true;
        }
    }

    private static void testVerticalWin() {
        Board b = new Board();
        for (int i = 0; i < 3; i++) {
            b.dropDisc(0, Disc.PLAYER_ONE);
            b.dropDisc(1, Disc.PLAYER_TWO);
        }
        check("no win after 3 in a column", b.findWinningCells().isEmpty());
        int row = b.dropDisc(0, Disc.PLAYER_ONE);
        check("disc lands on row 2 (fourth from bottom)", row == 2);
        check("vertical win found", b.findWinningCells().size() == 4 && b.isGameOver());
    }

    private static void testHorizontalWin() {
        Board b = new Board();
        // Win at the right edge: columns 3-6.
        for (int c = 3; c <= 6; c++) {
            b.dropDisc(c, Disc.PLAYER_ONE);
            if (c < 6) {
                b.dropDisc(c - 3, Disc.PLAYER_TWO);
            }
        }
        check("horizontal win at right edge", b.findWinningCells().size() == 4);
    }

    private static void testBothDiagonals() {
        // Down-right diagonal (\) for PLAYER_ONE. Helper discs are PLAYER_TWO.
        Board b = new Board();
        // Column heights needed for a "\" line from top-left (row 2, col 0) to (row 5, col 3):
        // col0 height 4, col1 height 3, col2 height 2, col3 height 1.
        Disc o = Disc.PLAYER_ONE, t = Disc.PLAYER_TWO;
        b.dropDisc(3, o);                                   // (5,3)
        b.dropDisc(2, t); b.dropDisc(2, o);                 // (5,2) (4,2)
        b.dropDisc(1, t); b.dropDisc(1, t); b.dropDisc(1, o); // (5,1) (4,1) (3,1)
        b.dropDisc(0, t); b.dropDisc(0, t); b.dropDisc(0, t); b.dropDisc(0, o); // (2,0) is o
        check("down-right diagonal win", b.findWinningCells().size() == 4);

        // Down-left diagonal (/) : mirror image.
        b = new Board();
        b.dropDisc(3, o);
        b.dropDisc(4, t); b.dropDisc(4, o);
        b.dropDisc(5, t); b.dropDisc(5, t); b.dropDisc(5, o);
        b.dropDisc(6, t); b.dropDisc(6, t); b.dropDisc(6, t); b.dropDisc(6, o);
        check("down-left diagonal win", b.findWinningCells().size() == 4);
    }

    private static void testFullColumnThrows() {
        Board b = new Board();
        // Alternate discs so no vertical four forms.
        for (int i = 0; i < Board.ROWS; i++) {
            b.dropDisc(0, (i / 2) % 2 == 0 ? Disc.PLAYER_ONE : Disc.PLAYER_TWO);
        }
        check("column reports full", b.isColumnFull(0));
        check("full column throws IllegalStateException", throwsState(b, 0, Disc.PLAYER_ONE));
    }

    private static void testMoveAfterGameOverThrows() {
        Board b = new Board();
        for (int i = 0; i < 3; i++) {
            b.dropDisc(0, Disc.PLAYER_ONE);
            b.dropDisc(1, Disc.PLAYER_TWO);
        }
        b.dropDisc(0, Disc.PLAYER_ONE);
        check("move after win throws IllegalStateException", throwsState(b, 2, Disc.PLAYER_TWO));
    }

    private static void testBadColumnThrows() {
        Board b = new Board();
        boolean ok = false;
        try {
            b.dropDisc(7, Disc.PLAYER_ONE);
        } catch (IllegalArgumentException e) {
            ok = true;
        }
        check("off-board column throws IllegalArgumentException", ok);
    }

    private static void testDraw() {
        // Column pattern that fills the board with no four in a row.
        // Pairs of columns alternate in blocks of two rows, shifted between column groups.
        Board b = new Board();
        int[] order = {0, 1, 2, 3, 4, 5, 6};
        // Fill column by column bottom to top using a known draw layout.
        Disc o = Disc.PLAYER_ONE, t = Disc.PLAYER_TWO;
        Disc[][] layout = new Disc[Board.ROWS][Board.COLS];
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                // rows grouped in pairs, columns grouped in pairs of alternating shift
                boolean flip = ((r / 2) + c) % 2 == 0;
                layout[r][c] = flip ? o : t;
            }
        }
        // Drop each column bottom to top; interleave so no intermediate win ends the game early
        // (column-by-column would only matter if a win occurred in the final layout).
        for (int c : order) {
            for (int r = Board.ROWS - 1; r >= 0; r--) {
                if (!b.isGameOver()) {
                    b.dropDisc(c, layout[r][c]);
                }
            }
        }
        boolean full = b.isFull();
        boolean noWin = b.findWinningCells().isEmpty();
        if (!(full && noWin)) {
            // Layout assumption failed: report rather than silently pass.
            System.out.println("NOTE  draw layout was not a draw (full=" + full + ", noWin=" + noWin + ")");
        }
        check("draw: full board, no winner, game over", full && noWin && b.isGameOver());
    }

    private static void testComputerOnlyPicksLegalColumns() {
        Board b = new Board();
        for (int i = 0; i < Board.ROWS; i++) {
            b.dropDisc(3, (i / 2) % 2 == 0 ? Disc.PLAYER_ONE : Disc.PLAYER_TWO);
        }
        ComputerStrategy cs = new ComputerStrategy(new Random(42));
        boolean ok = true;
        for (int i = 0; i < 200; i++) {
            if (cs.chooseColumn(b) == 3) {
                ok = false;
            }
        }

        
        check("computer never picks a full column", ok);
    }
}
