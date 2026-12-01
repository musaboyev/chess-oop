package board;

import java.util.ArrayList;
import java.util.List;
import pieces.Bishop;
import pieces.Color;
import pieces.King;
import pieces.Knight;
import pieces.Pawn;
import pieces.Piece;
import pieces.Queen;
import pieces.Rook;
import utils.Position;

/**
 * The chess board: an 8x8 grid where each square holds a Piece or null
 * (empty). It also keeps a list of captured pieces.
 */
public class Board {
    /** The 8x8 grid; grid[row][col], row 0 = rank 1, col 0 = file A. */
    private final Piece[][] grid;
    /** Pieces that have been captured so far. */
    private final List<Piece> captured;

    /**
     * Creates an empty board. Call {@link #setup()} to place the pieces.
     */
    public Board() {
        grid = new Piece[8][8];
        captured = new ArrayList<>();
    }

    /**
     * Places all 32 pieces on their standard starting squares.
     */
    public void setup() {
        placeBackRank(Color.WHITE, 0);
        placeBackRank(Color.BLACK, 7);
        for (int col = 0; col < 8; col++) {
            place(new Pawn(Color.WHITE, new Position(1, col)));
            place(new Pawn(Color.BLACK, new Position(6, col)));
        }
    }

    /**
     * Places the rooks, knights, bishops, queen and king of one side.
     *
     * @param color the side to place
     * @param row   the back-rank row (0 for white, 7 for black)
     */
    private void placeBackRank(Color color, int row) {
        place(new Rook(color, new Position(row, 0)));
        place(new Knight(color, new Position(row, 1)));
        place(new Bishop(color, new Position(row, 2)));
        place(new Queen(color, new Position(row, 3)));
        place(new King(color, new Position(row, 4)));
        place(new Bishop(color, new Position(row, 5)));
        place(new Knight(color, new Position(row, 6)));
        place(new Rook(color, new Position(row, 7)));
    }

    /**
     * Puts a piece on the square stored in its own position.
     *
     * @param piece the piece to place
     */
    public void place(Piece piece) {
        Position p = piece.getPosition();
        grid[p.getRow()][p.getCol()] = piece;
    }

    /**
     * Returns the piece on a square.
     *
     * @param position the square to look at
     * @return the piece there, or null if the square is empty
     */
    public Piece getPiece(Position position) {
        return grid[position.getRow()][position.getCol()];
    }

    /**
     * Moves the piece on {@code from} to {@code to}. If an enemy piece is on
     * {@code to}, it is captured. This method does not check legality;
     * the Game checks that first.
     *
     * @param from the starting square
     * @param to   the destination square
     * @return the captured piece, or null if nothing was captured
     */
    public Piece movePiece(Position from, Position to) {
        Piece moving = getPiece(from);
        Piece target = getPiece(to);
        if (target != null) {
            captured.add(target);
        }
        grid[to.getRow()][to.getCol()] = moving;
        grid[from.getRow()][from.getCol()] = null;
        moving.move(to);
        return target;
    }

    /**
     * Returns all pieces of one color that are still on the board.
     *
     * @param color the side to collect
     * @return the list of that side's pieces
     */
    public List<Piece> getPieces(Color color) {
        List<Piece> result = new ArrayList<>();
        for (Piece[] row : grid) {
            for (Piece p : row) {
                if (p != null && p.getColor() == color) {
                    result.add(p);
                }
            }
        }
        return result;
    }

    /**
     * Returns the pieces captured so far.
     *
     * @return the captured pieces, in capture order
     */
    public List<Piece> getCaptured() {
        return captured;
    }

    /**
     * Checks whether the given side's king is attacked by any enemy piece.
     *
     * @param color the side to check
     * @return true if that side is in check
     */
    public boolean isCheck(Color color) {
        Position kingPos = null;
        for (Piece p : getPieces(color)) {
            if (p.getSymbol() == 'K') {
                kingPos = p.getPosition();
            }
        }
        if (kingPos == null) {
            return false;
        }
        for (Piece enemy : getPieces(color.opposite())) {
            if (enemy.possibleMoves(this).contains(kingPos)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Removes every piece and clears the captured list (Phase 2: used by
     * New Game and Load Game).
     */
    public void clear() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid[row][col] = null;
            }
        }
        captured.clear();
    }

    /**
     * Reverses a move: puts the moved piece back on its starting square and
     * restores the captured piece, if any (Phase 2: used by Undo).
     *
     * @param moved    the piece that moved
     * @param from     the square it came from
     * @param to       the square it moved to
     * @param captured the piece it captured, or null
     */
    public void undoMove(Piece moved, Position from, Position to, Piece captured) {
        grid[from.getRow()][from.getCol()] = moved;
        moved.move(from);
        grid[to.getRow()][to.getCol()] = captured;
        if (captured != null) {
            this.captured.remove(captured);
        }
    }

    /**
     * Returns the moves a piece can legally make: its {@link Piece#possibleMoves}
     * minus any move that would leave its own king in check (Phase 3).
     * Each candidate move is tried on the board and then undone.
     *
     * @param piece the piece to check
     * @return the legal destination squares
     */
    public List<Position> legalMoves(Piece piece) {
        List<Position> legal = new ArrayList<>();
        Position from = piece.getPosition();
        for (Position to : piece.possibleMoves(this)) {
            Piece taken = movePiece(from, to);
            boolean leavesKingInCheck = isCheck(piece.getColor());
            undoMove(piece, from, to, taken);
            if (!leavesKingInCheck) {
                legal.add(to);
            }
        }
        return legal;
    }

    /**
     * Checks whether a side has at least one legal move.
     *
     * @param color the side to check
     * @return true if any of that side's pieces can legally move
     */
    public boolean hasLegalMove(Color color) {
        for (Piece p : getPieces(color)) {
            if (!legalMoves(p).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether a side is checkmated: in check with no legal move (Phase 3).
     *
     * @param color the side to check
     * @return true if that side is checkmated
     */
    public boolean isCheckmate(Color color) {
        return isCheck(color) && !hasLegalMove(color);
    }

    /**
     * Checks whether a side is stalemated: not in check but with no legal move
     * (optional rule, Phase 3).
     *
     * @param color the side to check
     * @return true if that side is stalemated
     */
    public boolean isStalemate(Color color) {
        return !isCheck(color) && !hasLegalMove(color);
    }

    /**
     * Prints the board: files A-H on top, ranks 8-1 on the left, pieces as
     * two-letter labels (e.g. "wK"), dark empty squares as "##" and light
     * empty squares as blanks.
     */
    public void display() {
        System.out.println("   A  B  C  D  E  F  G  H");
        for (int row = 7; row >= 0; row--) {
            StringBuilder line = new StringBuilder();
            line.append(row + 1).append(' ');
            for (int col = 0; col < 8; col++) {
                Piece p = grid[row][col];
                if (p != null) {
                    line.append(' ').append(p);
                } else if ((row + col) % 2 == 0) {
                    line.append(" ##");
                } else {
                    line.append("   ");
                }
            }
            System.out.println(line);
        }
    }
}
