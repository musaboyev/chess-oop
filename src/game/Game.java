package game;

import board.Board;
import java.util.Scanner;
import pieces.Piece;
import utils.InputParser;
import utils.Position;

/**
 * Runs a two-player chess game in the console: shows the board, asks the
 * current player for a move, validates it, applies it and switches turns.
 */
public class Game {
    /** The board being played on. */
    private final Board board;
    /** The white player. */
    private final Player white;
    /** The black player. */
    private final Player black;
    /** The player whose turn it is. */
    private Player currentTurn;
    /** Whether the game is still running. */
    private boolean running;

    /**
     * Creates a new game with a fresh board and two players.
     */
    public Game() {
        board = new Board();
        white = new Player(pieces.Color.WHITE);
        black = new Player(pieces.Color.BLACK);
    }

    /**
     * Sets up the pieces and gives the first move to White.
     */
    public void start() {
        board.setup();
        currentTurn = white;
        running = true;
    }

    /**
     * Main game loop: repeats display, prompt, validate and move until a
     * player types "quit" or input ends.
     *
     * @param in the scanner to read moves from
     */
    public void play(Scanner in) {
        while (running) {
            board.display();
            if (board.isCheck(currentTurn.getColor())) {
                System.out.println(currentTurn + " is in check!");
            }
            System.out.print(currentTurn + "'s move (e.g. E2 E4, or 'quit'): ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine().trim();
            if (line.equalsIgnoreCase("quit")) {
                end();
                break;
            }
            String error = tryMove(line);
            if (error != null) {
                System.out.println("Invalid move: " + error);
            } else {
                currentTurn = (currentTurn == white) ? black : white;
            }
            System.out.println();
        }
    }

    /**
     * Validates and, if legal, performs a move.
     *
     * @param input the move text typed by the player
     * @return null if the move was made, otherwise an error message
     */
    String tryMove(String input) {
        Position[] move = InputParser.parseMove(input);
        if (move == null) {
            return "use the format FROM TO, e.g. E2 E4.";
        }
        Position from = move[0];
        Position to = move[1];
        Piece piece = board.getPiece(from);
        if (piece == null) {
            return "there is no piece on " + from + ".";
        }
        if (piece.getColor() != currentTurn.getColor()) {
            return "the piece on " + from + " belongs to the other player.";
        }
        Piece target = board.getPiece(to);
        if (target != null && target.getColor() == piece.getColor()) {
            return "you cannot capture your own piece.";
        }
        if (!piece.possibleMoves(board).contains(to)) {
            return piece + " on " + from + " cannot move to " + to + ".";
        }
        Piece taken = board.movePiece(from, to);
        if (taken != null) {
            System.out.println(piece + " captures " + taken + " on " + to + ".");
        }
        return null;
    }

    /**
     * Ends the game.
     */
    public void end() {
        running = false;
        System.out.println("Game ended.");
    }
}
