package utils;

import board.Board;
import game.ChessGame;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import pieces.Bishop;
import pieces.Color;
import pieces.King;
import pieces.Knight;
import pieces.Pawn;
import pieces.Piece;
import pieces.Queen;
import pieces.Rook;

/**
 * Saves and loads games as plain text files (Phase 2, Feature 1).
 *
 * <p>File format: the first line is the side to move (WHITE or BLACK);
 * then 8 lines, rank 8 first, each with 8 space-separated squares written as
 * a piece label such as "wK" or "--" for an empty square.</p>
 */
public final class GameIO {

    /** Private constructor: this is a utility class. */
    private GameIO() {
    }

    /**
     * Writes the current position and turn to a file.
     *
     * @param game the game to save
     * @param file the file to write
     * @throws FileNotFoundException if the file cannot be created
     */
    public static void save(ChessGame game, File file) throws FileNotFoundException {
        Board board = game.getBoard();
        try (PrintWriter out = new PrintWriter(file)) {
            out.println(game.getCurrentTurn());
            for (int row = 7; row >= 0; row--) {
                StringBuilder line = new StringBuilder();
                for (int col = 0; col < 8; col++) {
                    Piece p = board.getPiece(new Position(row, col));
                    line.append(p == null ? "--" : p.toString());
                    if (col < 7) {
                        line.append(' ');
                    }
                }
                out.println(line);
            }
        }
    }

    /**
     * Replaces the game's position with the one stored in a file.
     * The move history is cleared, so Undo starts again from the loaded position.
     *
     * @param game the game to load into
     * @param file the file to read
     * @throws FileNotFoundException    if the file does not exist
     * @throws IllegalArgumentException if the file is not in the expected format
     */
    public static void load(ChessGame game, File file) throws FileNotFoundException {
        try (Scanner in = new Scanner(file)) {
            Color turn = Color.valueOf(in.next().trim());
            String[][] cells = new String[8][8];
            for (int row = 7; row >= 0; row--) {
                for (int col = 0; col < 8; col++) {
                    if (!in.hasNext()) {
                        throw new IllegalArgumentException("Save file is incomplete.");
                    }
                    cells[row][col] = in.next();
                }
            }
            game.newGame();
            Board board = game.getBoard();
            board.clear();
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    Piece p = createPiece(cells[row][col], new Position(row, col));
                    if (p != null) {
                        board.place(p);
                    }
                }
            }
            game.setCurrentTurn(turn);
        }
    }

    /**
     * Builds a piece from its two-letter label.
     *
     * @param label    a label like "wK", or "--" for empty
     * @param position the square the piece stands on
     * @return the new piece, or null for "--"
     * @throws IllegalArgumentException if the label is not recognized
     */
    public static Piece createPiece(String label, Position position) {
        if (label.equals("--")) {
            return null;
        }
        if (label.length() != 2) {
            throw new IllegalArgumentException("Bad square in save file: " + label);
        }
        Color color = label.charAt(0) == 'w' ? Color.WHITE : Color.BLACK;
        switch (label.charAt(1)) {
            case 'p': return new Pawn(color, position);
            case 'R': return new Rook(color, position);
            case 'N': return new Knight(color, position);
            case 'B': return new Bishop(color, position);
            case 'Q': return new Queen(color, position);
            case 'K': return new King(color, position);
            default: throw new IllegalArgumentException("Bad square in save file: " + label);
        }
    }
}
