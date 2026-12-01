package pieces;

import board.Board;
import java.util.List;
import utils.Position;

/**
 * The queen: slides any number of squares in all eight directions.
 */
public class Queen extends Piece {
    /** Queen directions: straight lines and diagonals. */
    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    /**
     * Creates a Queen.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Queen(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'Q';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        return slideMoves(board, DIRECTIONS);
    }
}
