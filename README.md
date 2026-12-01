# Console Chess — Phase 1 (CLI Backend)

A two-player chess game played in the terminal. CS 3354, Fall 2026 — Abbos Musaboyev.

## Requirements
- Java JDK 17 or newer (tested with JDK 21)
- No build tool or external libraries needed

## Run
From the project root:
```bash
javac -d out $(find src -name "*.java")
java -cp out game.Main
```
(Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName` then `java -cp out game.Main`)

Generate the Javadoc (opens as `doc/index.html`):
```bash
javadoc -d doc -sourcepath src -subpackages board:game:pieces:utils -private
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
- [x] Javadoc on every class, method and field

Not implemented yet (later phases):
- [ ] Checkmate / stalemate detection
- [ ] Preventing moves that leave your own king in check
- [ ] Castling, en passant, pawn promotion (optional in the instructions)

## Notes
- Individual submission (approved by the instructor), so there is no teammate PR to review; the branch/PR workflow is followed with a single feature branch.
- Planning document: `docs/PHASE1_PLAN.md`. AI usage notes: `docs/ai-usage/musaboyev.md`.
