package pieces;

import board.Board;
import java.util.ArrayList;
import java.util.List;
import utils.Position;

/**
 * The pawn: moves one square forward (two from its starting rank) and captures
 * one square diagonally forward. En passant and promotion are not implemented.
 */
public class Pawn extends Piece {

    /**
     * Creates a Pawn.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Pawn(Color color, Position position) {
        super(color, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public char getSymbol() {
        return 'p';
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Position> possibleMoves(Board board) {
        List<Position> moves = new ArrayList<>();
        int dir = getColor() == Color.WHITE ? 1 : -1;
        int startRow = getColor() == Color.WHITE ? 1 : 6;
        Position pos = getPosition();

        Position one = pos.offset(dir, 0);
        if (one.isOnBoard() && board.getPiece(one) == null) {
            moves.add(one);
            Position two = pos.offset(2 * dir, 0);
            if (pos.getRow() == startRow && board.getPiece(two) == null) {
                moves.add(two);
            }
        }
        for (int side : new int[] {-1, 1}) {
            Position diag = pos.offset(dir, side);
            if (diag.isOnBoard()) {
                Piece target = board.getPiece(diag);
                if (target != null && target.getColor() != getColor()) {
                    moves.add(diag);
                }
            }
        }
        return moves;
    }
}
