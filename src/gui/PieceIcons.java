package gui;

import pieces.Color;
import pieces.Piece;

/**
 * Maps pieces to Unicode chess symbols so each piece type is visually
 * distinct without needing image files.
 */
public final class PieceIcons {

    /** Private constructor: this is a utility class. */
    private PieceIcons() {
    }

    /**
     * Returns the Unicode chess symbol for a piece.
     *
     * @param piece the piece to draw (may be null)
     * @return the symbol, or an empty string for null
     */
    public static String symbol(Piece piece) {
        if (piece == null) {
            return "";
        }
        boolean white = piece.getColor() == Color.WHITE;
        switch (piece.getSymbol()) {
            case 'K': return white ? "♔" : "♚";
            case 'Q': return white ? "♕" : "♛";
            case 'R': return white ? "♖" : "♜";
            case 'B': return white ? "♗" : "♝";
            case 'N': return white ? "♘" : "♞";
            case 'p': return white ? "♙" : "♟";
            default: return "?";
        }
    }
}
