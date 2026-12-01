package utils;

/**
 * Utility class that turns user input into board positions.
 * All methods are static; the class is not meant to be instantiated.
 */
public final class InputParser {

    /** Private constructor: this is a utility class. */
    private InputParser() {
    }

    /**
     * Parses a single square such as "E2" or "e2".
     *
     * @param square the text of one square
     * @return the matching Position, or null if the text is not a valid square
     */
    public static Position parseSquare(String square) {
        if (square == null || square.length() != 2) {
            return null;
        }
        char file = Character.toUpperCase(square.charAt(0));
        char rank = square.charAt(1);
        if (file < 'A' || file > 'H' || rank < '1' || rank > '8') {
            return null;
        }
        return new Position(rank - '1', file - 'A');
    }

    /**
     * Parses a move such as "E2 E4". Extra spaces, lower case, a dash
     * ("e2-e4") or no separator ("e2e4") are also accepted.
     *
     * @param input the raw line typed by the player
     * @return an array {from, to}, or null if the format is invalid
     */
    public static Position[] parseMove(String input) {
        if (input == null) {
            return null;
        }
        String cleaned = input.trim().replace("-", " ");
        String[] parts = cleaned.split("\\s+");
        if (parts.length == 1 && parts[0].length() == 4) {
            parts = new String[] {parts[0].substring(0, 2), parts[0].substring(2)};
        }
        if (parts.length != 2) {
            return null;
        }
        Position from = parseSquare(parts[0]);
        Position to = parseSquare(parts[1]);
        if (from == null || to == null) {
            return null;
        }
        return new Position[] {from, to};
    }
}
