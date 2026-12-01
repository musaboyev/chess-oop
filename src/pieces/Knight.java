package pieces;

import board.Board;
import java.util.List;
import utils.Position;

/**
 * The knight: jumps in an L shape and can leap over other pieces.
 */
public class Knight extends Piece {
    /** The eight L-shaped jumps. */
    private static final int[][] JUMPS = {
        {2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };

    /**
     * Creates a Knight.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Knight(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'N';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        return stepMoves(board, JUMPS);
    }
}
