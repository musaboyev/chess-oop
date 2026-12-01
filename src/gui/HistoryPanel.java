package gui;

import game.ChessGame;
import game.MoveRecord;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import pieces.Color;

/**
 * Side panel showing the move history, the pieces captured by each side,
 * and an Undo button (Phase 2, Feature 3).
 */
public class HistoryPanel extends JPanel {
    /** The game whose history is shown. */
    private final ChessGame game;
    /** List model holding one line per move. */
    private final DefaultListModel<String> moves;
    /** Pieces captured by White. */
    private final JLabel capturedByWhite;
    /** Pieces captured by Black. */
    private final JLabel capturedByBlack;

    /**
     * Builds the history panel.
     *
     * @param game  the game to show
     * @param frame the main window, told when Undo is pressed
     */
    public HistoryPanel(ChessGame game, ChessFrame frame) {
        this.game = game;
        this.moves = new DefaultListModel<>();
        setLayout(new BorderLayout(4, 4));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setPreferredSize(new Dimension(230, 560));

        add(new JLabel("Move history"), BorderLayout.NORTH);
        add(new JScrollPane(new JList<>(moves)), BorderLayout.CENTER);

        capturedByWhite = new JLabel();
        capturedByBlack = new JLabel();
        capturedByWhite.setFont(new Font("Serif", Font.PLAIN, 22));
        capturedByBlack.setFont(new Font("Serif", Font.PLAIN, 22));
        JButton undo = new JButton("Undo");
        undo.addActionListener(e -> frame.undo());

        JPanel bottom = new JPanel(new GridLayout(5, 1, 2, 2));
        bottom.add(new JLabel("Captured by White:"));
        bottom.add(capturedByWhite);
        bottom.add(new JLabel("Captured by Black:"));
        bottom.add(capturedByBlack);
        bottom.add(undo);
        add(bottom, BorderLayout.SOUTH);
        refresh();
    }

    /**
     * Rebuilds the move list and captured-piece lists from the game.
     */
    public void refresh() {
        moves.clear();
        StringBuilder byWhite = new StringBuilder();
        StringBuilder byBlack = new StringBuilder();
        List<MoveRecord> history = game.getHistory();
        for (int i = 0; i < history.size(); i++) {
            MoveRecord m = history.get(i);
            moves.addElement((i + 1) + ". " + m);
            if (m.getCaptured() != null) {
                String symbol = PieceIcons.symbol(m.getCaptured());
                if (m.getPiece().getColor() == Color.WHITE) {
                    byWhite.append(symbol);
                } else {
                    byBlack.append(symbol);
                }
            }
        }
        capturedByWhite.setText(byWhite.length() == 0 ? "-" : byWhite.toString());
        capturedByBlack.setText(byBlack.length() == 0 ? "-" : byBlack.toString());
    }
}
