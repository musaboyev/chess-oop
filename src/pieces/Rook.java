package pieces;

import board.Board;
import java.util.List;
import utils.Position;

/**
 * The rook: slides any number of squares horizontally or vertically.
 */
public class Rook extends Piece {
    /** Rook directions: up, down, right, left. */
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    /**
     * Creates a Rook.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Rook(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'R';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        return slideMoves(board, DIRECTIONS);
    }
}
