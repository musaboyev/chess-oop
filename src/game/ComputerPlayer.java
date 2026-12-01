package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import pieces.Color;
import pieces.Piece;
import utils.Position;

/**
 * A simple computer opponent (extra credit). It only ever plays legal moves.
 * Strategy: play a checkmating move if one exists; otherwise prefer the
 * capture of the most valuable piece; otherwise a random legal move.
 */
public class ComputerPlayer {
    /** Random generator used to pick among equally good moves. */
    private final Random random = new Random();

    /**
     * Returns the value of a piece for choosing captures.
     *
     * @param p the piece (may be null)
     * @return 0 for null, otherwise pawn 1, knight/bishop 3, rook 5, queen 9, king 100
     */
    private static int value(Piece p) {
        if (p == null) {
            return 0;
        }
        switch (p.getSymbol()) {
            case 'p': return 1;
            case 'N': case 'B': return 3;
            case 'R': return 5;
            case 'Q': return 9;
            default: return 100;
        }
    }

    /**
     * Chooses and plays one move for the side to move.
     *
     * @param game the game to play in
     * @return the move that was made, or null if there was no legal move
     */
    public MoveRecord makeMove(ChessGame game) {
        if (game.isOver()) {
            return null;
        }
        Color me = game.getCurrentTurn();
        List<Position[]> best = new ArrayList<>();
        int bestScore = -1;
        for (Piece p : game.getBoard().getPieces(me)) {
            Position from = p.getPosition();
            for (Position to : game.getBoard().legalMoves(p)) {
                int score = value(game.getBoard().getPiece(to)) * 10;
                Piece taken = game.getBoard().movePiece(from, to);
                if (game.getBoard().isCheckmate(me.opposite())) {
                    score = 100000;
                } else if (game.getBoard().isCheck(me.opposite())) {
                    score += 2;
                }
                game.getBoard().undoMove(p, from, to, taken);
                if (score > bestScore) {
                    bestScore = score;
                    best.clear();
                }
                if (score == bestScore) {
                    best.add(new Position[] {from, to});
                }
            }
        }
        if (best.isEmpty()) {
            return null;
        }
        Position[] move = best.get(random.nextInt(best.size()));
        game.tryMove(move[0], move[1]);
        return game.getHistory().get(game.getHistory().size() - 1);
    }
}
