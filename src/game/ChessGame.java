package game;

import board.Board;
import java.util.ArrayList;
import java.util.List;
import pieces.Color;
import pieces.Piece;
import utils.Position;

/**
 * Game state used by the GUI: the board, whose turn it is, the move history
 * and whether the game is over. The GUI only calls methods on this class and
 * redraws itself from its state, so the game logic stays out of the GUI code.
 *
 * <p>Phase 2 rules: any piece may move to any square (no movement
 * validation), except onto a piece of its own color. Capturing a king ends
 * the game.</p>
 */
public class ChessGame {
    /** The board being played on. */
    private final Board board;
    /** Every move made so far, oldest first. */
    private final List<MoveRecord> history;
    /** The side whose turn it is. */
    private Color currentTurn;
    /** The winning side, or null while the game is still running. */
    private Color winner;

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
    }

    /**
     * Tries to move the piece on {@code from} to {@code to}.
     *
     * @param from the starting square
     * @param to   the destination square
     * @return null if the move was made, otherwise a short error message
     */
    public String tryMove(Position from, Position to) {
        if (isOver()) {
            return "The game is over. Start a new game from the Game menu.";
        }
        Piece piece = board.getPiece(from);
        if (piece == null) {
            return "There is no piece on " + from + ".";
        }
        if (from.equals(to)) {
            return "Choose a different square.";
        }
        Piece target = board.getPiece(to);
        if (target != null && target.getColor() == piece.getColor()) {
            return "You cannot capture your own piece.";
        }
        Piece taken = board.movePiece(from, to);
        history.add(new MoveRecord(piece, from, to, taken));
        if (taken != null && taken.getSymbol() == 'K') {
            winner = piece.getColor();
        }
        currentTurn = piece.getColor().opposite();
        return null;
    }

    /**
     * Takes back the last move, restoring any captured piece.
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
        return true;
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
     * Sets whose turn it is (used when loading a saved game).
     *
     * @param turn the side to move
     */
    public void setCurrentTurn(Color turn) {
        this.currentTurn = turn;
    }

    /**
     * Returns the winner.
     *
     * @return the winning side, or null if the game is not over
     */
    public Color getWinner() {
        return winner;
    }

    /**
     * Checks whether the game has ended.
     *
     * @return true once a winner has been decided
     */
    public boolean isOver() {
        return winner != null;
    }
}
