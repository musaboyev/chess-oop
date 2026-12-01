package utils;

/**
 * A square on the chess board, stored as a row and a column index (0-7).
 * Row 0 is rank 1 (White's back rank) and column 0 is file A.
 */
public class Position {
    /** Row index, 0 = rank 1, 7 = rank 8. */
    private final int row;
    /** Column index, 0 = file A, 7 = file H. */
    private final int col;

    /**
     * Creates a position from row and column indexes.
     *
     * @param row the row index (0 = rank 1)
     * @param col the column index (0 = file A)
     */
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the row index.
     *
     * @return the row (0-7 when on the board)
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column index.
     *
     * @return the column (0-7 when on the board)
     */
    public int getCol() {
        return col;
    }

    /**
     * Checks whether this position lies on the 8x8 board.
     *
     * @return true if both row and column are between 0 and 7
     */
    public boolean isOnBoard() {
        return row >= 0 && row <= 7 && col >= 0 && col <= 7;
    }

    /**
     * Returns a new position shifted by the given amounts.
     *
     * @param dRow change in row
     * @param dCol change in column
     * @return the shifted position (may be off the board)
     */
    public Position offset(int dRow, int dCol) {
        return new Position(row + dRow, col + dCol);
    }

    /**
     * Two positions are equal when they have the same row and column.
     *
     * @param other the object to compare with
     * @return true if other is a Position on the same square
     */
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Position)) {
            return false;
        }
        Position p = (Position) other;
        return row == p.row && col == p.col;
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     *
     * @return a hash code for this position
     */
    @Override
    public int hashCode() {
        return row * 8 + col;
    }

    /**
     * Returns the position in chess notation, e.g. "E2".
     *
     * @return the square name
     */
    @Override
    public String toString() {
        return "" + (char) ('A' + col) + (row + 1);
    }
}
