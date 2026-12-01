package pieces;

import board.Board;
import java.util.List;
import utils.Position;

/**
 * The bishop: slides any number of squares diagonally.
 */
public class Bishop extends Piece {
    /** Bishop directions: the four diagonals. */
    private static final int[][] DIRECTIONS = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    /**
     * Creates a Bishop.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Bishop(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'B';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        return slideMoves(board, DIRECTIONS);
    }
}
