import java.util.HashSet;
import java.util.Set;

/**
 * Problem: 0036. Valid Sudoku
 * Link: https://leetcode.com/problems/valid-sudoku/
 * Pattern: Hashing / Constraint Tracking (Row, Column, and 3x3 Box Sets)
 *
 * Approach:
 * - Maintain nine `HashSet<Character>` instances for rows (`rowSet`), columns
 *   (`colSet`), and 3x3 sub-boxes (`gridSet`).
 * - Map any cell `(i, j)` to its 3x3 box index (0 through 8) using
 *   `(i / 3) * 3 + (j / 3)`.
 * - Scan every cell on the 9x9 board in a single pass:
 *   - Skip empty cells (`'.'`).
 *   - For a digit, check if it already appears in the current row, column,
 *     or 3x3 box. Return `false` immediately if a duplicate is found.
 *   - Otherwise, record the digit in all three corresponding sets.
 * - Return `true` if the entire board satisfies all three constraints.
 *
 * Complexity:
 * - Time: O(1) — The board size is fixed at 9x9 (81 cells), so operations are
 *   bounded by a constant (generalized to an N x N board, it is O(N^2)).
 * - Space: O(1) — Each of the 27 sets holds at most 9 digits on a 9x9 board.
 */
class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSet = new HashSet[9];
        Set<Character>[] colSet = new HashSet[9];
        Set<Character>[] gridSet = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rowSet[i] = new HashSet<>();
            colSet[i] = new HashSet<>();
            gridSet[i] = new HashSet<>();
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int gridNo = (i / 3) * 3 + (j / 3);
                char cell = board[i][j];

                if (cell != '.') {
                    boolean isPresentInRow = rowSet[i].contains(cell);
                    boolean isPresentInCol = colSet[j].contains(cell);
                    boolean isPresentInGrid = gridSet[gridNo].contains(cell);

                    if (isPresentInRow || isPresentInCol || isPresentInGrid) {
                        return false;
                    }

                    rowSet[i].add(cell);
                    colSet[j].add(cell);
                    gridSet[gridNo].add(cell);
                }
            }
        }

        return true;
    }
}