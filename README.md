
# Connect Four (JavaFX): Submission README

## 1. Group Members

| Group Member | Contributions |
|---|---|
| Patrick Pree-Addo | Model and UI development |
| Hana Abdallah | Model and UI development |

## 2. Individual Contributions

| Contributor | Contribution | Type |
|---|---|---|
| Patrick Pree-Addo | Board.java and BestScore.java | File |
| Patrick Pree-Addo | CellView.java | File |
| Patrick Pree-Addo | Created a smarter computer opponent | Bonus feature |
| Patrick Pree-Addo | Created an Undo Last Move button | Bonus feature |
| Patrick Pree-Addo | Created a falling disc animation | Bonus feature |
| Hana Abdallah | Player.java and ComputerStrategy.java | File |
| Hana Abdallah | ConnectFourApp.java | File |
| Hana Abdallah | Created a computer thinking delay | Bonus feature |
| Hana Abdallah | Created a session win tally | Bonus feature |
| Hana Abdallah | Created keyboard controls | Bonus feature |

---

## 3. Completion Checklist

### Model

- [x] Board.java
- [x] Player.java
- [x] BestScore.java
- [x] ComputerStrategy.java
- [x] All tests in ModelTest pass

### User Interface

- [x] CellView.java
- [x] ConnectFourApp.java: window, status bar, and settings panel
- [x] Two player mode works
- [x] Play the computer mode works
- [x] Hover preview works
- [x] Win highlighting and draw message work
- [x] New Game with confirmation works
- [x] How to Play button works
- [x] Best Score button works
- [x] Disc color selection works
- [x] Move counter updates correctly

### Optional Bonus Features

- [x] Smarter Computer Opponent
- [x] Undo Last Move
- [x] Falling Disc Animation
- [x] Computer Thinking Delay
- [x] Session Win Tally
- [x] Keyboard Controls

---

## 4. Bonus Features

| Feature Name | What It Does | Files and Methods Changed or Added | How to See It Working | Anything That Does Not Work Perfectly |
|---|---|---|---|---|
| Smarter Computer Opponent | Plays a move that wins immediately if one exists. Otherwise it blocks the human player's immediate winning move or plays randomly. | ComputerStrategy.java chooseColumn(); Board.java wouldWin() findWinningCells(); ConnectFourApp.java animateDisc() playColumn() | Select "Play the Computer" and create a situation where either player is one move away from winning. The computer should attempt to win or block the player's move. | None reported |
| Undo Last Move | Removes the most recent disc and updates the move counter and game over state. When playing against the computer it undoes both the computer's and player's moves. | Board.java undoLastMove() dropDisc() moveHistory() ConnectFourApp.java undoMove() buildSettingsPanel() refresh() | Start a game and place a disc. Click the Undo button and the previous move should disappear. When playing against the computer both moves should be removed. | None reported |
| Falling Disc Animation | Animates the disc dropping down the column instead of appearing instantly. | ConnectFourApp.java animateDisc() handleColumnClick() playColumn(); CellView.java showDisc() clear() | Start a game and click any available column. The disc should visibly fall into the lowest available position. | None reported |
| Computer Thinking Delay | Adds a short 500 millisecond pause before the computer makes its move to make gameplay feel more natural. | ConnectFourApp.java animateDisc() PauseTransition | Select "Play the Computer" and place a disc. A "Computer is thinking..." message should appear briefly before the computer moves. | None reported |
| Session Win Tally | Keeps track of how many games each player wins during the current session. The tally updates whenever a player wins. | ConnectFourApp.java updateWinTally() playColumn() buildStatusBar() undoMove() | Play until someone wins. The winning player's tally should increase. Start another game to continue tracking wins. | None reported |
| Keyboard Controls | Allows the player to press number keys 1 through 7 to drop a disc into the corresponding column. | ConnectFourApp.java start() handleColumnClick() animateDisc() | Start a game and press any number key from 1 to 7. The disc should drop into the corresponding column. | None reported |

---

## 5. Bugs and Problems

### Known Bugs

No known bugs were found during final testing.

### Final Testing

The game was tested in both two player mode and computer mode. The required features and all six optional bonus features were tested and worked as expected.

The game correctly handles disc placement and turn switching. Win detection and draw detection work as expected. The New Game button resets the board and the Undo button removes previous moves.

The Best Score feature and session win tally were also tested. The session win tally continues tracking wins when a new game starts and resets when the application is restarted.

All ModelTest tests passed successfully.



