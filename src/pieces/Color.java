package pieces;

/**
 * The two sides in a chess game.
 */
public enum Color {
    /** The white side, which moves first. */
    WHITE,
    /** The black side. */
    BLACK;

    /**
     * Returns the opposite color.
     *
     * @return BLACK for WHITE, WHITE for BLACK
     */
    public Color opposite() {
        return this == WHITE ? BLACK : WHITE;
    }

    /**
     * Returns the one-letter prefix used when printing pieces ('w' or 'b').
     *
     * @return 'w' for white, 'b' for black
     */
    public char prefix() {
        return this == WHITE ? 'w' : 'b';
    }
}
