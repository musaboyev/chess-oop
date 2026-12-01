package game;

import java.util.Scanner;

/**
 * Entry point: starts a console chess game.
 */
public class Main {

    /** Private constructor: Main only holds the entry point. */
    private Main() {
    }

    /**
     * Starts the game and runs the main loop.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Game game = new Game();
        game.start();
        game.play(in);
        in.close();
    }
}
