# Chess — Console (Phase 1), Swing GUI (Phase 2), Integrated Game (Phase 3)

A two-player chess game in Java, playable in the terminal or in a Swing window. CS 3354, Fall 2026 — Abbos Musaboyev.

## Requirements
- Java JDK 17 or newer (tested with JDK 21)
- No build tool or external libraries needed

## Run
From the project root, compile once:
```bash
javac -d out $(find src -name "*.java")
```
Console version (Phase 1):
```bash
java -cp out game.Main
```
GUI version (Phases 2-3; the current code enforces the Phase 3 rules):
```bash
java -cp out gui.ChessFrame
```
(Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName` then `java -cp out game.Main`)

Generate the Javadoc (opens as `doc/index.html`):
```bash
javadoc -d doc -sourcepath src -subpackages board:game:gui:pieces:utils -private
```

## How to play
- White moves first. Type a move as `FROM TO`, e.g. `E2 E4`.
- Also accepted: lower case (`e2 e4`), extra spaces, `e2-e4`, `e2e4`.
- Captures happen automatically when you move onto an enemy piece.
- Type `quit` to end the game.

Example session:
```
   A  B  C  D  E  F  G  H
8  bR bN bB bQ bK bB bN bR
7  bp bp bp bp bp bp bp bp
6     ##    ##    ##    ##
5  ##    ##    ##    ##
4     ##    ##    ##    ##
3  ##    ##    ##    ##
2  wp wp wp wp wp wp wp wp
1  wR wN wB wQ wK wB wN wR
White's move (e.g. E2 E4, or 'quit'): e2 e4
...
Black's move (e.g. E2 E4, or 'quit'): e2 e3
Invalid move: the piece on E2 belongs to the other player.
```

## Project structure
| Package | Classes | Responsibility |
|---|---|---|
| `pieces` | `Piece` (abstract), `Pawn`, `Rook`, `Knight`, `Bishop`, `Queen`, `King`, `Color` | Piece data and movement rules |
| `board` | `Board` | 8x8 grid, setup, moving/capturing, check detection, display |
| `game` | `Game`, `Player`, `Main` | Turn loop, input validation, entry point |
| `utils` | `Position`, `InputParser` | Square coordinates and input parsing |

## Features
Implemented:
- [x] 8x8 board with A-H / 1-8 labels, `##` dark squares, correct starting setup
- [x] Abstract `Piece` with a subclass per piece type, each with its own `possibleMoves()`
- [x] Tolerant input parsing; invalid input shows an error and never crashes the loop
- [x] Turn alternation (White first)
- [x] Validation: format, empty square, wrong side's piece, capturing own piece, piece movement rules (incl. blocked paths)
- [x] Automatic captures (captured pieces are tracked)
- [x] Check warning at the start of a turn
- [x] (Phase 3) Checkmate ends the game; moves that leave your king in check are rejected
- [x] Javadoc on every class, method and field

Added in Phase 3 (see below): checkmate/stalemate detection, preventing moves that leave your own king in check, automatic promotion to a queen.
Not implemented: castling, en passant.

## Notes
- Individual submission (approved by the instructor), so there is no teammate PR to review; the branch/PR workflow is followed with a single feature branch.
- Planning document: `docs/PHASE1_PLAN.md`. AI usage notes: `docs/ai-usage/musaboyev.md`.

## Phase 2 — Swing GUI

### How to play (GUI)
- Click a piece to select it (its square turns yellow), then click the destination square.
- Clicking another piece of the same color switches the selection; clicking the selected square again deselects it.
- As required for Phase 2, there is **no movement validation**: any piece can move to any square, except onto a piece of its own color.
- Moving onto an opponent's piece captures it. **Capturing a king** shows a pop-up declaring the winner, and the board stops accepting moves (start again with Game > New Game).

### Extra features implemented
1. **Menu bar with game controls** (Game menu): New Game resets the board; Save Game writes the position and side to move to a text file; Load Game restores it.
2. **Game history panel with Undo**: lists every move (e.g. `wN G1-F3`, `wN F3xE5 (bp)`), shows the pieces captured by each side, and Undo takes back the last move, including restoring a captured piece.

### Which code is Phase 2
| File | What it does |
|---|---|
| `src/gui/ChessFrame.java` | Main window, Game menu, status line, winner pop-up, GUI entry point |
| `src/gui/BoardPanel.java` | 8x8 board with A-H / 1-8 labels, click-to-move |
| `src/gui/HistoryPanel.java` | Move history, captured pieces, Undo button |
| `src/gui/PieceIcons.java` | Unicode chess symbols for each piece |
| `src/game/ChessGame.java` | Game state used by the GUI (turn, history, winner) |
| `src/game/MoveRecord.java` | One recorded move, used for history and Undo |
| `src/utils/GameIO.java` | Save/Load as a text file |
| `src/board/Board.java` | Added `clear()` and `undoMove()` |

The piece classes and the rest of the Phase 1 model are reused unchanged; the GUI only calls `ChessGame` and redraws from its state.

### Known limitations (Phase 2)
- Moves are not validated (by design for this phase); turns are shown but not enforced.
- Saving stores the position and side to move, not the move history, so Undo starts fresh after loading.

## Phase 3 — Integrated GUI chess game

![GUI screenshot](docs/phase3_gui_screenshot.png)

### What changed
The GUI is now connected to the real chess rules. Both front ends (console `game.Main` and GUI `gui.ChessFrame`) use the same backend class, `ChessGame`, so they enforce exactly the same rules.

- **Legal moves only:** each piece moves by its own rules (`possibleMoves`), and blocked paths are respected.
- **Turns enforced:** only the side to move can select a piece.
- **No self-check:** `Board.legalMoves()` tries each move and rejects any that leaves the mover's king in check. Illegal moves do not change the board or the turn.
- **Check:** the status line shows `CHECK!` and the king in check is highlighted red.
- **Checkmate:** ends the game and a pop-up announces the winner (no more king capturing).
- **Move hints:** selecting a piece highlights its legal destination squares in green.
- Menu (New/Save/Load) and history panel with Undo from Phase 2 still work with the rules on.

### Optional rules implemented
- **Stalemate** is detected and ends the game as a draw.
- **Pawn promotion:** a pawn reaching the last rank automatically becomes a queen (Undo restores the pawn).

### Not implemented / known limitations
- Castling and en passant.
- Promotion is always to a queen (no piece choice).
- Draw by repetition, 50-move rule, and insufficient material are not detected.
- Save files store the position and side to move, not the move history.

### Which code changed in Phase 3
| File | Change |
|---|---|
| `src/board/Board.java` | `legalMoves()`, `hasLegalMove()`, `isCheckmate()`, `isStalemate()` |
| `src/game/ChessGame.java` | Turn enforcement, self-check rejection, checkmate/stalemate, promotion |
| `src/game/MoveRecord.java` | Records promotions (for history and Undo) |
| `src/game/Game.java` | Console version now uses `ChessGame` (same rules as the GUI); unused `Player` class removed |
| `src/gui/BoardPanel.java` | Legal-move highlights, red king in check, turn-aware selection |
| `src/gui/ChessFrame.java` | Check status, checkmate/stalemate pop-up |
| `docs/uml_class_diagram.png` | UML class diagram (source: `docs/uml_class_diagram.dot`, Graphviz) |

## UML class diagram
![UML class diagram](docs/uml_class_diagram.png)

## Extra credit — Computer opponent
Turn on **Game > Play vs Computer (Black)** in the GUI. You play White; after each of your moves the computer replies as Black.
`game.ComputerPlayer` only plays legal moves (it uses the same `Board.legalMoves()` as the human player). Strategy: play checkmate if available, otherwise capture the most valuable piece it can (giving check breaks ties), otherwise a random legal move.
