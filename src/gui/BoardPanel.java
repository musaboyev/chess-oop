package gui;

import game.ChessGame;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.util.ArrayList;
import java.util.List;
import pieces.Piece;
import utils.Position;

/**
 * Draws the 8x8 board with file (A-H) and rank (1-8) labels and handles
 * click-to-move: the first click selects a piece, the second click chooses
 * the destination square. In Phase 3 only the side to move can select a
 * piece, its legal destinations are highlighted, and a king in check is
 * shown in red.
 */
public class BoardPanel extends JPanel {
    /** Light square color. */
    private static final java.awt.Color LIGHT = new java.awt.Color(240, 217, 181);
    /** Dark square color. */
    private static final java.awt.Color DARK = new java.awt.Color(181, 136, 99);
    /** Highlight color for the selected square. */
    private static final java.awt.Color SELECTED = new java.awt.Color(246, 246, 105);
    /** Highlight color for squares the selected piece can legally move to. */
    private static final java.awt.Color TARGET = new java.awt.Color(130, 190, 120);
    /** Highlight color for the king of the side in check. */
    private static final java.awt.Color CHECK = new java.awt.Color(230, 90, 90);

    /** The game whose board is shown. */
    private final ChessGame game;
    /** The window, notified after each attempted move. */
    private final ChessFrame frame;
    /** One label per square: squares[row][col], row 0 = rank 1. */
    private final JLabel[][] squares;
    /** The square selected by the first click, or null. */
    private Position selected;
    /** Legal destinations of the selected piece (Phase 3). */
    private List<Position> targets = new ArrayList<>();

    /**
     * Builds the board panel.
     *
     * @param game  the game to display
     * @param frame the main window, told when a move is attempted
     */
    public BoardPanel(ChessGame game, ChessFrame frame) {
        this.game = game;
        this.frame = frame;
        this.squares = new JLabel[8][8];
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(8, 8));
        grid.setPreferredSize(new Dimension(560, 560));
        for (int row = 7; row >= 0; row--) {
            for (int col = 0; col < 8; col++) {
                JLabel square = new JLabel("", SwingConstants.CENTER);
                square.setOpaque(true);
                square.setFont(new Font("Serif", Font.PLAIN, 48));
                final Position pos = new Position(row, col);
                square.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        handleClick(pos);
                    }
                });
                squares[row][col] = square;
                grid.add(square);
            }
        }

        JPanel files = new JPanel(new GridLayout(1, 8));
        JPanel ranks = new JPanel(new GridLayout(8, 1));
        for (int i = 0; i < 8; i++) {
            files.add(new JLabel(String.valueOf((char) ('A' + i)), SwingConstants.CENTER));
            ranks.add(new JLabel(String.valueOf(8 - i), SwingConstants.CENTER));
        }
        ranks.setPreferredSize(new Dimension(24, 560));
        files.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 0));

        add(files, BorderLayout.NORTH);
        add(ranks, BorderLayout.WEST);
        add(grid, BorderLayout.CENTER);
        refresh();
    }

    /**
     * Handles a click on a square: select a piece, or move the selected piece.
     *
     * @param pos the clicked square
     */
    private void handleClick(Position pos) {
        if (selected != null && !selected.equals(pos)) {
            Piece clicked = game.getBoard().getPiece(pos);
            if (clicked != null && clicked.getColor() == game.getCurrentTurn()) {
                select(pos);
                refresh();
                return;
            }
            String error = game.tryMove(selected, pos);
            select(null);
            refresh();
            frame.afterMoveAttempt(error);
            return;
        }
        if (selected != null) {
            select(null);
        } else {
            Piece clicked = game.getBoard().getPiece(pos);
            if (clicked != null && clicked.getColor() == game.getCurrentTurn() && !game.isOver()) {
                select(pos);
            } else if (clicked != null && !game.isOver()) {
                frame.afterMoveAttempt("It is " + ChessGame.name(game.getCurrentTurn()) + "'s turn.");
            }
        }
        refresh();
    }

    /**
     * Selects a square (or clears the selection) and looks up its legal moves.
     *
     * @param pos the square to select, or null to clear
     */
    private void select(Position pos) {
        selected = pos;
        targets = pos == null ? new ArrayList<>() : game.legalMovesFrom(pos);
    }

    /**
     * Clears the current selection when the game is over, or when the selected
     * square no longer holds a piece (after New Game, Load, or Undo).
     *
     * @param over whether the game has ended
     */
    public void clearSelectionIfOver(boolean over) {
        if (over || (selected != null && game.getBoard().getPiece(selected) == null)) {
            select(null);
        }
    }

    /**
     * Redraws every square from the current board state.
     */
    public void refresh() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                JLabel square = squares[row][col];
                square.setText(PieceIcons.symbol(game.getBoard().getPiece(pos)));
                square.setForeground(java.awt.Color.BLACK);
                Piece piece = game.getBoard().getPiece(pos);
                if (pos.equals(selected)) {
                    square.setBackground(SELECTED);
                } else if (targets.contains(pos)) {
                    square.setBackground(TARGET);
                } else if (piece != null && piece.getSymbol() == 'K'
                        && piece.getColor() == game.getCurrentTurn() && game.isInCheck()) {
                    square.setBackground(CHECK);
                } else {
                    square.setBackground((row + col) % 2 == 0 ? DARK : LIGHT);
                }
            }
        }
    }
}
