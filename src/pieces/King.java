package pieces;

import board.Board;
import java.util.List;
import utils.Position;

/**
 * The king: moves one square in any direction (castling not implemented).
 */
public class King extends Piece {
    /** One step in each of the eight directions. */
    private static final int[][] STEPS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    /**
     * Creates a King.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public King(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'K';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        return stepMoves(board, STEPS);
    }
}
