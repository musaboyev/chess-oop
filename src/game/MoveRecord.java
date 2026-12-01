package game;

import pieces.Piece;
import utils.Position;

/**
 * One move that was made in the game: which piece moved, from where, to
 * where, and what (if anything) it captured. Keeping these records makes the
 * move history and Undo possible (Phase 2).
 */
public class MoveRecord {
    /** The piece that moved. */
    private final Piece piece;
    /** The square the piece started on. */
    private final Position from;
    /** The square the piece moved to. */
    private final Position to;
    /** The piece captured by this move, or null. */
    private final Piece captured;

    /**
     * Creates a record of a move.
     *
     * @param piece    the piece that moved
     * @param from     its starting square
     * @param to       its destination square
     * @param captured the captured piece, or null if none
     */
    public MoveRecord(Piece piece, Position from, Position to, Piece captured) {
        this.piece = piece;
        this.from = from;
        this.to = to;
        this.captured = captured;
    }

    /**
     * Returns the piece that moved.
     *
     * @return the moving piece
     */
    public Piece getPiece() {
        return piece;
    }

    /**
     * Returns the starting square.
     *
     * @return the from-square
     */
    public Position getFrom() {
        return from;
    }

    /**
     * Returns the destination square.
     *
     * @return the to-square
     */
    public Position getTo() {
        return to;
    }

    /**
     * Returns the captured piece.
     *
     * @return the captured piece, or null if nothing was captured
     */
    public Piece getCaptured() {
        return captured;
    }

    /**
     * Returns a readable description such as "wN G1-F3" or "wN F3xE5 (bp)".
     *
     * @return the move in text form
     */
    @Override
    public String toString() {
        if (captured == null) {
            return piece + " " + from + "-" + to;
        }
        return piece + " " + from + "x" + to + " (" + captured + ")";
    }
}
