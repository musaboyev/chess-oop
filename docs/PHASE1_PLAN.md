# Phase 1 Plan — Console Chess (CLI Backend)

Developer: Abbos Musaboyev (`musaboyev`) — individual submission (approved by instructor).

## Branches
- `main` — stable, graded version
- `dev` — integration branch
- `feature/musaboyev` — all of my development; merged into `dev` by PR, then `dev` into `main` by PR

## Milestone 1 — Project setup and core model
Tasks:
- Create packages: `pieces`, `board`, `game`, `utils`
- `pieces.Color` enum (WHITE/BLACK, `opposite()`)
- `utils.Position` (row, col, `isOnBoard()`, `toString()` as "E2")
- Abstract `pieces.Piece` (color, position, abstract `possibleMoves()`, `move()`)

Manual tests:
- Project compiles with `javac -d out $(find src -name "*.java")`
- `new Position(1, 4).toString()` prints `E2`

## Milestone 2a — Sliding pieces
Tasks:
- `Rook`, `Bishop`, `Queen` (sliding moves, stop at the first piece)

Commit: `Milestone 2a: sliding pieces (Rook, Bishop, Queen)`

## Milestone 2b — Stepping pieces
Tasks:
- `Knight`, `King` (single steps / jumps)

Commit: `Milestone 2b: stepping pieces (Knight, King)`

## Milestone 2c — Pawn movement
Tasks:
- `Pawn` (one or two forward from start rank, diagonal capture)

Commit: `Milestone 2c: Pawn with double step and diagonal capture`

Manual tests:
- Knight on B1 at the start can only go to A3 and C3
- Rook on A1 at the start has no moves (blocked by own pieces)
- Pawn on E2 can go to E3 or E4; not to E5

## Milestone 3 — Board setup and display
Tasks:
- `Board` with an 8x8 `Piece[][]` (null = empty) and a captured-pieces list
- `setup()` places all 32 pieces
- `display()` prints files A-H on top, ranks 8-1 on the left, `##` on dark empty squares

Manual tests:
- Printed starting board matches the sample in the project instructions
- A1 is a dark square, rank 8 is printed at the top

## Milestone 4 — CLI workflow
Tasks:
- `utils.InputParser` parses "E2 E4" (also lower case, extra spaces, "e2-e4", "e2e4")
- `Game` loop: display board, show whose turn it is, prompt, validate, move, switch turns
- Validation: format, piece exists, piece belongs to current player, no capturing own piece, move allowed by the piece's rules
- `quit` command; README and Javadoc

Manual tests:
- `E2 E4` then `e7 e5` works and turns alternate
- `hello`, `z9 a1`, empty line → error message, game continues
- Moving a black piece on White's turn → error
- `D1 D2` at the start → "cannot capture your own piece"
