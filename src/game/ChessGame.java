package game;

import board.Board;
import java.util.ArrayList;
import java.util.List;
import pieces.Color;
import pieces.Piece;
import pieces.Queen;
import utils.Position;

/**
 * Game state shared by the GUI and the console version: the board, whose
 * turn it is, the move history, and the result. The GUI only calls methods
 * on this class and redraws itself from its state, so all chess rules live
 * in the backend.
 *
 * <p>Phase 3 rules: players alternate turns; a piece may only make moves
 * allowed by its own movement rules; a move that would leave the mover's
 * king in check is rejected without changing the board or the turn; the game
 * ends at checkmate (or stalemate, as a draw). A pawn reaching the last rank
 * is promoted to a queen automatically.</p>
 */
public class ChessGame {
    /** The board being played on. */
    private final Board board;
    /** Every move made so far, oldest first. */
    private final List<MoveRecord> history;
    /** The side whose turn it is. */
    private Color currentTurn;
    /** The winning side, or null while the game is running or drawn. */
    private Color winner;
    /** True once the game has ended by stalemate. */
    private boolean draw;

    /**
     * Creates a game and sets up the starting position.
     */
    public ChessGame() {
        board = new Board();
        history = new ArrayList<>();
        newGame();
    }

    /**
     * Resets the board to the starting position and clears the history.
     */
    public void newGame() {
        board.clear();
        board.setup();
        history.clear();
        currentTurn = Color.WHITE;
        winner = null;
        draw = false;
    }

    /**
     * Returns the legal destination squares for the piece on a square, if it
     * belongs to the side to move (used by the GUI to highlight moves).
     *
     * @param from the square of the piece
     * @return the legal destinations, or an empty list
     */
    public List<Position> legalMovesFrom(Position from) {
        Piece piece = board.getPiece(from);
        if (isOver() || piece == null || piece.getColor() != currentTurn) {
            return new ArrayList<>();
        }
        return board.legalMoves(piece);
    }

    /**
     * Tries to move the piece on {@code from} to {@code to}. Illegal moves
     * leave the board and the turn unchanged.
     *
     * @param from the starting square
     * @param to   the destination square
     * @return null if the move was made, otherwise a short error message
     */
    public String tryMove(Position from, Position to) {
        if (isOver()) {
            return "The game is over. Start a new game.";
        }
        Piece piece = board.getPiece(from);
        if (piece == null) {
            return "There is no piece on " + from + ".";
        }
        if (piece.getColor() != currentTurn) {
            return "It is " + name(currentTurn) + "'s turn.";
        }
        Piece target = board.getPiece(to);
        if (target != null && target.getColor() == piece.getColor()) {
            return "You cannot capture your own piece.";
        }
        if (!piece.possibleMoves(board).contains(to)) {
            return piece + " on " + from + " cannot move to " + to + ".";
        }
        if (!board.legalMoves(piece).contains(to)) {
            return "That move would leave your king in check.";
        }

        Piece taken = board.movePiece(from, to);
        MoveRecord record = new MoveRecord(piece, from, to, taken);
        int lastRow = piece.getColor() == Color.WHITE ? 7 : 0;
        if (piece.getSymbol() == 'p' && to.getRow() == lastRow) {
            Piece queen = new Queen(piece.getColor(), to);
            board.place(queen);
            record.setPromotedTo(queen);
        }
        history.add(record);
        currentTurn = currentTurn.opposite();

        if (board.isCheckmate(currentTurn)) {
            winner = currentTurn.opposite();
        } else if (board.isStalemate(currentTurn)) {
            draw = true;
        }
        return null;
    }

    /**
     * Takes back the last move, restoring any captured piece and undoing a
     * promotion.
     *
     * @return true if a move was undone, false if there was nothing to undo
     */
    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        MoveRecord last = history.remove(history.size() - 1);
        board.undoMove(last.getPiece(), last.getFrom(), last.getTo(), last.getCaptured());
        currentTurn = last.getPiece().getColor();
        winner = null;
        draw = false;
        return true;
    }

    /**
     * Checks whether the side to move is in check.
     *
     * @return true if the current player's king is attacked
     */
    public boolean isInCheck() {
        return board.isCheck(currentTurn);
    }

    /**
     * Returns the board.
     *
     * @return the current board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Returns the move history, oldest first.
     *
     * @return the list of moves made so far
     */
    public List<MoveRecord> getHistory() {
        return history;
    }

    /**
     * Returns whose turn it is.
     *
     * @return the side to move
     */
    public Color getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Sets whose turn it is (used when loading a saved game) and re-checks
     * whether the loaded position is already finished.
     *
     * @param turn the side to move
     */
    public void setCurrentTurn(Color turn) {
        this.currentTurn = turn;
        winner = board.isCheckmate(turn) ? turn.opposite() : null;
        draw = board.isStalemate(turn);
    }

    /**
     * Returns the winner.
     *
     * @return the winning side, or null if there is no winner (yet)
     */
    public Color getWinner() {
        return winner;
    }

    /**
     * Checks whether the game ended in a draw (stalemate).
     *
     * @return true if the game is drawn
     */
    public boolean isDraw() {
        return draw;
    }

    /**
     * Checks whether the game has ended.
     *
     * @return true after checkmate or stalemate
     */
    public boolean isOver() {
        return winner != null || draw;
    }

    /**
     * Returns "White" or "Black".
     *
     * @param color the side
     * @return its display name
     */
    public static String name(Color color) {
        return color == Color.WHITE ? "White" : "Black";
    }
}
