package pieces;

import board.Board;
import java.util.ArrayList;
import java.util.List;
import utils.Position;

/**
 * Abstract base class for every chess piece. It stores what all pieces share
 * (color and position) and leaves the movement rules to each subclass.
 */
public abstract class Piece {
    /** The side this piece belongs to. */
    private final Color color;
    /** The square this piece currently stands on. */
    private Position position;

    /**
     * Creates a piece of the given color on the given square.
     *
     * @param color    the piece's side
     * @param position the starting square
     */
    public Piece(Color color, Position position) {
        this.color = color;
        this.position = position;
    }

    /**
     * Returns this piece's color.
     *
     * @return WHITE or BLACK
     */
    public final Color getColor() {
        return color;
    }

    /**
     * Returns the square this piece is on.
     *
     * @return the current position
     */
    public final Position getPosition() {
        return position;
    }

    /**
     * Moves this piece to a new square (only updates the piece's own record;
     * the Board is responsible for updating the grid).
     *
     * @param newPosition the destination square
     */
    public void move(Position newPosition) {
        this.position = newPosition;
    }

    /**
     * Returns every square this piece could move to from its current position,
     * following its movement rules. Squares occupied by pieces of the same color
     * are never included. (Leaving one's own king in check is not checked yet.)
     *
     * @param board the current board, used to see which squares are blocked
     * @return a list of reachable squares
     */
    public abstract List<Position> possibleMoves(Board board);

    /**
     * Returns the one-letter symbol of this piece type, e.g. 'K' for king.
     *
     * @return the piece letter
     */
    public abstract char getSymbol();

    /**
     * Returns the two-character label printed on the board, e.g. "wK".
     *
     * @return the color prefix followed by the piece symbol
     */
    @Override
    public String toString() {
        return "" + color.prefix() + getSymbol();
    }

    /**
     * Helper for sliding pieces (rook, bishop, queen): walks in each direction
     * until it hits the edge or a piece. An enemy piece's square is included
     * (capture); a friendly piece's square is not.
     *
     * @param board      the current board
     * @param directions array of {rowStep, colStep} pairs
     * @return the reachable squares
     */
    protected List<Position> slideMoves(Board board, int[][] directions) {
        List<Position> moves = new ArrayList<>();
        for (int[] d : directions) {
            Position next = position.offset(d[0], d[1]);
            while (next.isOnBoard()) {
                Piece other = board.getPiece(next);
                if (other == null) {
                    moves.add(next);
                } else {
                    if (other.getColor() != color) {
                        moves.add(next);
                    }
                    break;
                }
                next = next.offset(d[0], d[1]);
            }
        }
        return moves;
    }

    /**
     * Helper for stepping pieces (knight, king): tries each single jump and
     * keeps the ones that are on the board and not occupied by a friendly piece.
     *
     * @param board   the current board
     * @param offsets array of {rowStep, colStep} pairs
     * @return the reachable squares
     */
    protected List<Position> stepMoves(Board board, int[][] offsets) {
        List<Position> moves = new ArrayList<>();
        for (int[] d : offsets) {
            Position next = position.offset(d[0], d[1]);
            if (!next.isOnBoard()) {
                continue;
            }
            Piece other = board.getPiece(next);
            if (other == null || other.getColor() != color) {
                moves.add(next);
            }
        }
        return moves;
    }
}
