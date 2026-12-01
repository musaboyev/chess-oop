package game;

import java.util.Scanner;
import utils.InputParser;
import utils.Position;

/**
 * Console front end: shows the board, asks the current player for a move in
 * the console, and passes it to {@link ChessGame}. Since Phase 3 the console
 * and the GUI share the same backend, so both enforce the same rules
 * (turns, legal moves, check, checkmate).
 */
public class Game {
    /** The shared game logic. */
    private final ChessGame game;
    /** Whether the loop should keep running. */
    private boolean running;

    /**
     * Creates a new console game.
     */
    public Game() {
        game = new ChessGame();
    }

    /**
     * Resets the board and gives the first move to White.
     */
    public void start() {
        game.newGame();
        running = true;
    }

    /**
     * Main loop: repeats display, prompt, validate and move until the game
     * ends, a player types "quit", or input ends.
     *
     * @param in the scanner to read moves from
     */
    public void play(Scanner in) {
        while (running) {
            game.getBoard().display();
            if (game.isOver()) {
                end();
                break;
            }
            String player = ChessGame.name(game.getCurrentTurn());
            if (game.isInCheck()) {
                System.out.println(player + " is in check!");
            }
            System.out.print(player + "'s move (e.g. E2 E4, or 'quit'): ");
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
            }
            System.out.println();
        }
    }

    /**
     * Parses a move and asks the backend to make it.
     *
     * @param input the move text typed by the player
     * @return null if the move was made, otherwise an error message
     */
    String tryMove(String input) {
        Position[] move = InputParser.parseMove(input);
        if (move == null) {
            return "use the format FROM TO, e.g. E2 E4.";
        }
        int before = game.getBoard().getCaptured().size();
        String error = game.tryMove(move[0], move[1]);
        if (error == null && game.getBoard().getCaptured().size() > before) {
            MoveRecord last = game.getHistory().get(game.getHistory().size() - 1);
            System.out.println(last.getPiece() + " captures " + last.getCaptured() + " on "
                    + last.getTo() + ".");
        }
        return error;
    }

    /**
     * Ends the game and prints the result.
     */
    public void end() {
        running = false;
        if (game.getWinner() != null) {
            System.out.println("Checkmate! " + ChessGame.name(game.getWinner()) + " wins.");
        } else if (game.isDraw()) {
            System.out.println("Stalemate - the game is a draw.");
        }
        System.out.println("Game ended.");
    }
}
