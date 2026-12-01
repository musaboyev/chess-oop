package game;

import pieces.Color;

/**
 * A player in the game, identified by the color they play.
 */
public class Player {
    /** The side this player controls. */
    private final Color color;

    /**
     * Creates a player for the given side.
     *
     * @param color the side this player controls
     */
    public Player(Color color) {
        this.color = color;
    }

    /**
     * Returns this player's color.
     *
     * @return WHITE or BLACK
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns a readable name such as "White".
     *
     * @return the player's display name
     */
    @Override
    public String toString() {
        return color == Color.WHITE ? "White" : "Black";
    }
}
