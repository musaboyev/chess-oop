package gui;

import game.ChessGame;
import game.ComputerPlayer;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.Timer;
import pieces.Color;
import java.awt.BorderLayout;
import java.awt.Font;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import utils.GameIO;

/**
 * The main GUI window: board in the center, move history on the right,
 * a status line on top, and a Game menu (New / Save / Load / Exit).
 */
public class ChessFrame extends JFrame {
    /** The game being shown. */
    private final ChessGame game;
    /** The board view. */
    private final BoardPanel boardPanel;
    /** The history view. */
    private final HistoryPanel historyPanel;
    /** Status line showing whose turn it is or the last error. */
    private final JLabel status;
    /** The computer opponent (extra credit). */
    private final ComputerPlayer computer = new ComputerPlayer();
    /** When true, the computer plays Black. */
    private boolean vsComputer;

    /**
     * Builds and lays out the window.
     */
    public ChessFrame() {
        super("Chess");
        game = new ChessGame();
        boardPanel = new BoardPanel(game, this);
        historyPanel = new HistoryPanel(game, this);
        status = new JLabel();
        status.setFont(new Font("SansSerif", Font.BOLD, 16));
        status.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));

        setJMenuBar(buildMenu());
        setLayout(new BorderLayout());
        add(status, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        add(historyPanel, BorderLayout.EAST);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        updateStatus(null);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Creates the Game menu with New, Save, Load and Exit (Phase 2, Feature 1).
     *
     * @return the menu bar
     */
    private JMenuBar buildMenu() {
        JMenu menu = new JMenu("Game");
        JMenuItem newGame = new JMenuItem("New Game");
        JMenuItem save = new JMenuItem("Save Game...");
        JMenuItem load = new JMenuItem("Load Game...");
        JMenuItem exit = new JMenuItem("Exit");
        JCheckBoxMenuItem computerItem = new JCheckBoxMenuItem("Play vs Computer (Black)");
        computerItem.addActionListener(e -> {
            vsComputer = computerItem.isSelected();
            computerMoveIfNeeded();
        });
        newGame.addActionListener(e -> {
            game.newGame();
            refreshAll(null);
        });
        save.addActionListener(e -> saveGame());
        load.addActionListener(e -> loadGame());
        exit.addActionListener(e -> System.exit(0));
        menu.add(newGame);
        menu.addSeparator();
        menu.add(save);
        menu.add(load);
        menu.addSeparator();
        menu.add(computerItem);
        menu.addSeparator();
        menu.add(exit);
        JMenuBar bar = new JMenuBar();
        bar.add(menu);
        return bar;
    }

    /**
     * Called by the board panel after a move attempt. Shows an error, or
     * announces the winner if the game just ended.
     *
     * @param error the error message, or null if the move was made
     */
    public void afterMoveAttempt(String error) {
        refreshAll(error);
        if (error == null) {
            announceIfOver();
            computerMoveIfNeeded();
        }
    }

    /**
     * If the computer opponent is on and it is Black's turn, lets the
     * computer move after a short pause (extra credit).
     */
    private void computerMoveIfNeeded() {
        if (!vsComputer || game.isOver() || game.getCurrentTurn() != Color.BLACK) {
            return;
        }
        Timer timer = new Timer(400, e -> {
            computer.makeMove(game);
            refreshAll(null);
            announceIfOver();
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Shows the game-over pop-up when the game has just ended.
     */
    private void announceIfOver() {
        if (game.isOver()) {
            String message = game.isDraw()
                    ? "Stalemate! " + ChessGame.name(game.getCurrentTurn())
                      + " has no legal moves. The game is a draw."
                    : "Checkmate! " + ChessGame.name(game.getWinner()) + " wins!";
            JOptionPane.showMessageDialog(this, message, "Game over",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Takes back the last move (Phase 2, Feature 3).
     */
    public void undo() {
        boardPanel.clearSelectionIfOver(true);
        if (!game.undo()) {
            refreshAll("Nothing to undo.");
            return;
        }
        refreshAll(null);
    }

    /**
     * Lets the user pick a file and saves the game to it.
     */
    private void saveGame() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("chess-save.txt"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                GameIO.save(game, chooser.getSelectedFile());
                refreshAll(null);
                status.setText("Game saved to " + chooser.getSelectedFile().getName() + ".");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not save: " + ex.getMessage());
            }
        }
    }

    /**
     * Lets the user pick a saved file and loads it.
     */
    private void loadGame() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                GameIO.load(game, chooser.getSelectedFile());
                refreshAll(null);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not load: " + ex.getMessage());
            }
        }
    }

    /**
     * Redraws the board, history and status line.
     *
     * @param error an error to show in the status line, or null
     */
    private void refreshAll(String error) {
        boardPanel.clearSelectionIfOver(game.isOver());
        boardPanel.refresh();
        historyPanel.refresh();
        updateStatus(error);
    }

    /**
     * Updates the status line.
     *
     * @param error an error to show, or null to show whose turn it is
     */
    private void updateStatus(String error) {
        if (error != null) {
            status.setText(error);
        } else if (game.isOver()) {
            status.setText(game.isDraw()
                    ? "Game over - stalemate (draw). Use Game > New Game to play again."
                    : "Game over - checkmate, " + ChessGame.name(game.getWinner())
                      + " wins. Use Game > New Game to play again.");
        } else if (game.isInCheck()) {
            status.setText(ChessGame.name(game.getCurrentTurn()) + " to move - CHECK!");
        } else {
            status.setText(ChessGame.name(game.getCurrentTurn()) + " to move");
        }
    }

    /**
     * Starts the GUI.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChessFrame().setVisible(true));
    }
}
