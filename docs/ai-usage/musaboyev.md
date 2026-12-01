# AI Usage Notes — musaboyev

### 2026-11-30 — Project plan
- Asked: Claude to turn the Phase 1 instructions and rubric into a plan with four milestones, tasks, and manual tests.
- Used or changed: used the milestone structure; set branch names for an individual submission; split Milestone 2 into three smaller commits (2a/2b/2c) after reading my team's Phase 1 feedback about model classes arriving in one big update.
- Result or feedback: plan committed as docs/PHASE1_PLAN.md before any code.
- AI created the commit: no

### 2026-11-30 — Core model (Color, Position, Piece)
- Asked: Claude to generate the Color enum, Position, and the abstract Piece class.
- Used or changed: reviewed the generated code; made `Piece.getColor()` and `Piece.getPosition()` final so subclasses cannot override them (suggestion from my team's Phase 1 feedback).
- Result or feedback: compiles; Position prints squares like "E2".
- AI created the commit: no

### 2026-11-30 — Piece subclasses
- Asked: Claude to generate the six piece subclasses, with shared helpers (slideMoves / stepMoves) in Piece to avoid duplicated movement code.
- Used or changed: reviewed each class; committed them in three steps: sliding pieces (Rook, Bishop, Queen), stepping pieces (Knight, King), and Pawn.
- Result or feedback: knight/rook/pawn manual tests from the plan pass.
- AI created the commit: no

### 2026-11-30 — Board and display
- Asked: Claude to generate the Board class (setup, movePiece, isCheck, display) with output matching the sample board.
- Used or changed: replaced the `instanceof King` check in `Board.isCheck()` with `p.getSymbol() == 'K'`, following my team's feedback about avoiding instanceof chains.
- Result or feedback: starting board matches the instruction PDF sample.
- AI created the commit: no

### 2026-11-30 — Input parsing and game loop
- Asked: Claude to generate InputParser (tolerant input) and the Game loop with move validation.
- Used or changed: reviewed the validation order in `Game.tryMove` (format → piece exists → correct side → no friendly capture → piece's movement rules); tested lowercase, extra spaces, `e2-e4`, `e2e4`, and invalid inputs like `hello` and `z9 a1`; kept it as generated.
- Result or feedback: invalid inputs show an error and never crash the loop.
- AI created the commit: no


### 2026-11-30 — Phase 2: GUI game state (ChessGame, MoveRecord, Board additions)
- Asked: Claude to generate a ChessGame class the GUI could call (turn, history, winner), a MoveRecord class, and Board.clear()/undoMove().
- Used or changed: reviewed the generated classes; kept the Phase 1 Piece and Board model unchanged apart from the two new Board methods.
- Result or feedback: tested that capturing the king ends the game and that Undo restores a captured piece.
- AI created the commit: no

### 2026-11-30 — Phase 2: Swing board and click-to-move
- Asked: Claude to generate the Swing board (BoardPanel, PieceIcons) with alternating squares, coordinate labels, and click-to-move.
- Used or changed: reviewed and ran it on my Mac; kept as generated.
- Result or feedback: pieces display correctly; moved pieces and captured with click-and-move; capturing the king showed the winner pop-up and locked the board.
- AI created the commit: no

### 2026-11-30 — Phase 2: menu (New/Save/Load) and history panel with Undo
- Asked: Claude to generate ChessFrame's Game menu, GameIO (text save format), and HistoryPanel.
- Used or changed: reviewed and tested; kept as generated.
- Result or feedback: New Game resets the board; history panel lists moves and captured pieces; Undo after a capture (wQ D1xE7) put the queen back and restored the pawn.
- AI created the commit: no



### 2026-11-30 — Phase 3: rule enforcement in the backend
- Asked: Claude to add legal-move filtering (no self-check), checkmate, stalemate, and automatic queen promotion to Board/ChessGame, and to make the console Game use ChessGame so both front ends share the rules.
- Used or changed: reviewed the changes; removed the unused Player class.
- Result or feedback: Fool's Mate (f2f3, e7e5, g2g4, d8h4) ends in checkmate for Black; a move that ignores check is rejected and the turn does not change.
- AI created the commit: no

### 2026-11-30 — Phase 3: GUI integration
- Asked: Claude to update BoardPanel/ChessFrame to highlight legal moves, show check, and announce checkmate.
- Used or changed: ran it on my Mac; kept as generated.
- Result or feedback: selecting a piece shows green legal squares, the king in check turns red, and checkmate shows a winner pop-up.
- AI created the commit: no

### 2026-11-30 — Phase 3: UML class diagram
- Asked: Claude to draw the class diagram from the final code (Graphviz source in docs/uml_class_diagram.dot).
- Used or changed: checked that the classes and relationships match the code.
- Result or feedback: diagram committed as docs/uml_class_diagram.png and included in the submission PDF.
- AI created the commit: no


### 2026-11-30 — Extra credit: computer opponent
- Asked: Claude to add a computer player for Black that only plays legal moves.
- Used or changed: reviewed the strategy (mate if possible, otherwise best capture, otherwise random legal move); tested it in the GUI.
- Result or feedback: after each White move the computer replies with a legal move.
- AI created the commit: no