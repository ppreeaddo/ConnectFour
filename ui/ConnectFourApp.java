package ui;

import java.util.Optional;
import java.util.Random;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.BestScore;
import model.Board;
import model.ComputerStrategy;
import model.Disc;
import model.Player;

/**
 * The JavaFX window for Connect Four. This class builds the screen, forwards clicks to the
 * model (Board), and redraws the screen from the model. It contains no game rules.
 * JavaFX starts in main(), which calls launch(). launch() creates an object of this class
 * and calls start(), which is how our code gets a chance to build the window.
 */
public class ConnectFourApp extends Application {
    // TODO: Familiarize yourself with these class attributes before moving forward with completing this file as these variables will be referenced by name

    // The play area. It holds one CellView per cell of the board.
    private final GridPane grid = new GridPane();
    // The three labels of the status bar. Their text is set in newGame() and refresh().
    private final Label titleLabel = new Label();
    private final Label movesLabel = new Label();
    private final Label statusLabel = new Label();
    // The settings controls.
    private final ColorPicker colorOne = new ColorPicker();
    private final ColorPicker colorTwo = new ColorPicker();
    private final ToggleGroup modeGroup = new ToggleGroup();
    private final RadioButton twoPlayers = new RadioButton("Two players");
    private final RadioButton vsComputer = new RadioButton("Play the computer");

    // The model. A new Board is created for every game, in newGame().
    private Board board;
    // cells[row][col] is the picture (CellView) of board.getDisc(row, col).
    private CellView[][] cells;
    private Player playerOne;
    private Player playerTwo;
    private Player current;
    private ComputerStrategy computer;

    // The last color each picker held that was allowed. A picker changes BEFORE its
    // action code runs, so to undo a bad choice we need to remember the previous color.
    private Color lastColorOne = Color.RED;
    private Color lastColorTwo = Color.GOLD;

    // Best score of this session (Section 2.4). It is a field, so it is created once when
    // the app starts and survives every New Game. Before anyone has won, there is no best score 
    // TODO: Create a new private final BestScore and invoke the constructor with numMoves set to Integer.MAX_VALUE and the player set to a blank string


    /**
     * Builds the window: a BorderPane with the status bar on top, the settings panel on the
     * right, and the board in the center, then starts the first game.
     */
    @Override
    public void start(Stage stage) {
        // You can play around with the insets and colors and anything else you want to make this visually how you want it to look
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        // TODO: Set the top of root to be buildStatusBar() (use root.setTop())
        
        // TODO: Set the right of root to be buildSettingsPanel() (use root.setRight())

        // TODO: Set the center of root to be grid
        root.setCenter(grid);

        grid.setHgap(4);   // horizontal gap between cells
        grid.setVgap(4);   // vertical gap between cells
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.CENTER);   // keep the board in the middle of the blue area
        grid.setStyle("-fx-background-color: royalblue;");
        BorderPane.setMargin(grid, new Insets(10));

        newGame();   // creates the first board

        // TODO: Create a new Scene object with root and a width of 860 and height of 640

        // TODO: Set stage's scene as the above scene object

        // TODO: Set stage's title to "Connect Four"

        stage.show();
    }

    // Builds the top bar: who is playing, the move counter, and whose turn it is.
    private VBox buildStatusBar() {
        titleLabel.setFont(Font.font(24));

        // TODO: Create a new VBox called bar with spacing 8 and pass in titleLabel, movesLabel, and statusLabel
        // You can do this in one line with the constructor. 

        // TODO: Uncomment the below line and return bar instead of null
        // bar.setPadding(new Insets(0, 0, 10, 0));
        return null;
    }

    // Builds the right-hand panel: game mode, disc colors, and the buttons.
    private VBox buildSettingsPanel() {
        // a) Game mode: two radio buttons in one ToggleGroup (selecting one deselects the other).
        Label modeLabel = new Label("Game mode");
        
        // TODO: Set the toggle group of twoPlayers and vsComputer to modeGroup. Select twoPlayers by default (use .setSelected(true))



        // TODO: Set the tooltip of twoPlayers and vsComputer with a short description of what the gamemodes are (use .setTooltip(new Tooltip("...")))



        // The players are created in newGame(), so choosing a mode must start a fresh game.
        // This is safe since these radio buttons are only enabled while no disc has been dropped,
        // so there is never a game in progress to lose.
        twoPlayers.setOnAction(event -> newGame());
        // TODO: Replicate the above lambda for the vsComputer radioButton to make it also call newGame()


        // b) Disc colors. The two colors cannot be identical.
        Label colorLabel = new Label("Disc colors");

        // TODO: Set the value of colorOne to lastColorOne and the value of colorTwo to lastColorTwo (use .setValue(...))


        // TODO: Set a tooltip for colorOne and colorTwo indicating what each of the pickers do (use .setTooltip(new Tooltip("...")))


        // The following code will check to see if the color of both player's pieces match using lambdas
        colorOne.setOnAction(event -> {
            // TODO: Write a conditional statement such that if colorOne's value matches colorTwo's value (use colorOne.getValue().equals(...)), showColorWarning() is called
            // TODO: Additionally, set colorOne's value back to lastColorOne (.setValue(...))
            // TODO: In the else block (when colorOne does not equal colorTwo), just set lastColorOne to colorOne's current value


            // TODO: Call refresh after the if-else block

        });
        colorTwo.setOnAction(event -> {
            // TODO: Write a conditional statement such that if colorTwo's value matches colorOne's value (use colorTwo.getValue().equals(...)), showColorWarning() is called
            // TODO: Additionally, set colorTwo's value back to lastColorTwo (.setValue(...))
            // TODO: In the else block (when colorTwo does not equal colorOne), just set lastColorTwo to colorTwo's current value


            // TODO: Call refresh after the if-else block

        });

        // c) New Game. Ask for confirmation only if a game is in progress
        //    (at least one disc dropped and the game is not over yet).
        Button newGameButton = new Button("New Game");
        newGameButton.setTooltip(new Tooltip("Start a new game"));
        newGameButton.setOnAction(event -> {
            // TODO: Write a conditional such that if the current number of moves (use board.getMoves()) is more than 0 and the game is NOT over (use board.isGameOver()):
            //      TODO: Create a new Alert called gameInProgressAlert (or something similar) that is of AlertType.CONFIRMATION
            //      TODO: Set the alert's title to "New Game", the header text to something like "A game is currently in progress",
            //            and the content text to something such as "Starting a new game will end the current one. Are you sure?"
            //      TODO: Create an Optional<ButtonType> called result and set it equal to gameInProgressAlert.showAndWait() that will store which button was pressed (OK or Cancel)
            //      TODO: Write a conditional such that if result.isPresent() AND result.get() == ButtonType.OK, newGame() is called
            // TODO: Else (from the initial conditional) there is not a game in progress, so just call newGame()
        });

        // d) How to Play
        Button howToPlayButton = new Button("How to Play");
        howToPlayButton.setTooltip(new Tooltip("Show the rules of Connect Four"));
        howToPlayButton.setOnAction(event -> {
            // TODO: Create an Alert of type AlertType.INFORMATION and set the title to be something like "How to Play". You can also set the headerText to null

            // TODO: Set the alert's content text to be a brief description of how to play the game (you can use \n to break up the description into new lines)

            // TODO: Call showAndWait() on the alert to show it when the button is pressed

        });

        // e) Best Score
        Button bestScoreButton = new Button("Best Score");
        bestScoreButton.setTooltip(new Tooltip("Show the fastest win of this session"));
        bestScoreButton.setOnAction(event -> {
            // TODO: Just like before, create an alert of type AlertType.INFORMATION and set the title to "Best Score". You can also set the headerText to null

            // TODO: Write a conditional such that if the bestScore object's (line 70) number of moves (use the getter method) equals Integer.MAX_VALUE:
            //      TODO: This means that there isn't currently a base score, so set the alert's contentText to be something like "No games won yet"
            // TODO: Else, a game has been won and you can set the contentText of the alert to indicate who the player was and what their best score was
            // TODO: After the else, call showAndWait() on the alert to show it when the button is pressed

        });

        VBox panel = new VBox(10, modeLabel, twoPlayers, vsComputer,
                colorLabel, colorOne, colorTwo,
                newGameButton, howToPlayButton, bestScoreButton);
        panel.setPadding(new Insets(10));
        return panel;
    }

    // Starts a fresh game: new model objects, a rebuilt board on screen, controls re-enabled.
    private void newGame() {
        // 1. A new Board for every game.
        // TODO: Create a new board object and assign it to the board class attribute


        // 2. Players. Player 2 is the computer only if "Play the computer" is selected.
        // TODO: Create a boolean againstComputer (or similar) that corresponds to whether the vsComputer radioButton is selected (use .isSelected())
        // TODO: Set the playerOne class attribute to a new Player object. Initialize this object with a name (Player 1), the corresponding Disc type, and false for the computer field
        // TODO: Set the playerTwo class attribute to a new Player object. If againstComputer is true, initialize the name as Computer. Otherwise initialize the name as Player 2.
        //       Initialize the object with the corresponding disc type and true/false for the computer field depending on the type of player this is


        computer = new ComputerStrategy(new Random());
        current = playerOne;

        // TODO: Set titleLabel's text to be "[playerOne's name] vs [playerTwo's name]"
        titleLabel.setText(playerOne.getName() + " vs " + playerTwo.getName());

        // 3. Bind (not set) the move label so it updates itself whenever the model changes.
        //    Each new game has a new Board with a new property, so we bind again here.
        //    Once a label is bound, calling setText on it would throw an exception.
        // TODO: bind movesLabel's textProperty to board's movesProperty. To do this, you'll want to use .bind() with
        //       Bindings.concat("Moves: ", boards_moves_property). You can use .asString() to convert the movesProperty to a String to do the concatenation


        // 4. Rebuild the grid of cells. Each cell is declared inside the loops, because a
        //    lambda can only use a variable that never changes.
        grid.getChildren().clear();
        cells = new CellView[Board.ROWS][Board.COLS];
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                // TODO: Create a new CellView called cell initialized with (r, c)
                // TODO: Set that cell's OnMouseClicked event to be a lambda expression ( event -> ... )
                //       This lambda should call handleColumnClick with this cell's column
                // TODO: Use a lambda in the same exact way for handleColumnEnter
                // TODO: Use a lambda in the same exact way for handleColumnExit
                // TODO: set cells at [r][c] to this cell
                // TODO: call grid.add() and add the cell, column, and row
                //       Remember: When adding cells to a gridpane, the syntax is add(node, column, row)
            }
        }

        // 5. Re-enable the four settings controls.
        // TODO: call setSettingsDisabled and set it to false
        

        // 6. Draw everything.
        refresh();
    }

    // Handles a click anywhere in a column. This method is kept short since most of the work is done in playColumn().
    private void handleColumnClick(int col) {
        try {
            // TODO: Call playColumn() with col. This is the human player's move


            // If the game goes on and it is now the computer's turn, it plays too.
            // TODO: Check if the game isn't over yet and if 'current' has switched over to a computer player
            //       If so, call playColumn() using computer's chooseColumn method

        } catch (IllegalArgumentException | IllegalStateException e) {
            // TODO: Call showMessage with the exception's message (use .getMessage())

        }
    }

    // One complete move for the current player. Used for both human and computer moves,
    // so these steps are written only once. Throws whatever Board.dropDisc throws (the exception propagates 
    // up through this method).
    private void playColumn(int col) {
        // TODO: Call the dropDisc method defined in board. Use col and current's disc type

        // TODO: Ensure the settings are disabled after a disc is dropped. Use setSettingsDisabled().


        boolean won = !board.findWinningCells().isEmpty();
        // TODO: Write a conditional such that if won is false and the game is not over (use the method defined in the Board class for this check),
        //       'current' switches to the other player. The conditional ensures that the switch only occurs if the game hasn't ended yet.


        // Redraw before any dialog, so the player sees the final disc and the gold
        // highlight while the win or draw message is on screen.
        // TODO: Call refresh()


        // TODO: Write a conditional such that if won is true, announceWin is called.
        // TODO: Else if the board is full (use the method defined in the Board class for this check), show a message indicating a draw (make use of the showMessage method)


    }

    // Announces a win. A human winner is asked for a name and may set a new best score.
    private void announceWin() {
        // TODO: First check to see if 'current' is a computer. If so, show a message (use the showMessage method) indicating that the computer won and return.


        // TODO: Create a new TextInputDialog object and set the title appropriately to indicate a win

        // TODO: Set the headerText to say something like: "[current_name] won in [board_moves] moves!"

        // TODO: Set the contentText (the prompt) to be "Name:"

        // TODO: Create an Optional<String> called result and set it equal to your TextInputDialog object's showAndWait() method call. This holds the entered text (or is empty if cancel was clicked)
        //       You may complete the below line accordingly for this step (replace null)
        Optional<String> result = null;

        String name = current.getName();
        if (result.isPresent() && !result.get().trim().isEmpty()) {
            name = result.get().trim();
        }

        // Only a strictly lower move count replaces the record, so a tie keeps the old record holder
        // TODO: Write a conditional such that ONLY if the total number of moves on this board (use the method from the Board class to get the number of moves) is less than
        //       the bestScore object's number of moves, bestScore's player name is reassigned to the name variable above and bestScore's number of moves is likewise reassigned
        //       to the board's total number of moves (again, use the getter method from the Board class for this)


        // TODO: Finally, call showMessage with a String like: "[name] wins in [number of moves] moves!"

    }

    // Shows the hover preview at the top of the column under the mouse.
    // Nothing to do here. This method is done for you
    private void handleColumnEnter(int col) {
        if (!board.isGameOver() && !board.isColumnFull(col)) {
            // The model only knows PLAYER_ONE or PLAYER_TWO; colorFor turns that into a Color.
            cells[0][col].showPreview(colorFor(current.getDisc()));
        }
    }

    // Removes the hover preview. refresh() works because the preview is never stored in
    // the model: redrawing every cell from the model makes any cell without a real disc
    // look empty again.
    private void handleColumnExit(int col) {
        // TODO: The only thing this method has to to is call refresh, so do so here

    }

    // Redraws every cell and the status label from the model.
    private void refresh() {
        if (board == null) {
            return;   // Since this can be called before the first game
        }
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                // TODO: Create a Disc variable here (you can call it disc or something similar) to hold board's disc at [r][c]. You can use the getDisc method defined in the Board class
                Disc disc = board.getDisc(r, c);

                // TODO: Write a conditional such that if the disc variable you just made is Disc.EMPTY, cells[r][c].clear() is called
                //       Remember, .clear() resets the view back to an empty hole on the board which is the equivalent of "removing the disc" from the board
                // TODO: Else, if disc is not Disc.EMPTY, it must be a player's, so call showDisc(colorFor(disc)) on cells[r][c].
                //       This does the opposite of the previous conditional. Instead of showing the empty hole, we now show whatever color corresponds to the player's disc instead


            }
        }
        // statusLabel is not bound, so it is updated and set by hand here
        if (!board.isGameOver()) {
            // If the game isn't over...
            // TODO: Set statusLabel's text to indicate whose turn it is (remember, "current" stores the player variable for the current player, so use that to get their name)

        } else if (board.findWinningCells().isEmpty()) {
            // Otherwise if the game is over but there aren't any winning cells (a draw)...
            // TODO: Set statusLabel's text to indicate that the game is over and it was a draw

        } else {
            // Else the game was won by someone
            // TODO: Set statusLabel's text to indicate the the game is over and the current player wins (like before, you can use "current" to know who this player is and get their name)

        }

        // Since we drew the discs earlier in this method (with showDisc in the loop above), 
        // we can highlight any winning cells. Order matters because if these steps were reversed
        // (and we highlighted BEFORE drawing them) the loop above would just draw over it.
        // findWinningCells() gives {row, col} pairs (or an empty list if no pairs exist and nobody has won).
        // The enhanced for loop is done for you. Again, "cell" is a {row, col} array of size two
        for (int[] cell : board.findWinningCells()) {
            // TODO: call .highlight() on the cells class attribute matrix at the [row][col] index stored in "cell"

        }
    }

    // Turns the model's Disc into the Color the player picked. (The model never stores a Color)
    private Color colorFor(Disc disc) {
        if (disc == Disc.PLAYER_ONE) {
            // TODO: Return colorOne's value. null is a placeholder. Replace this with the correct line
            return null;
        } else {
            // TODO: Return colorTwo's value. null is a placeholder. Replace this with the correct line
            return null;
        }
    }

    // Enables or disables the four mode and color controls together.
    private void setSettingsDisabled(boolean disabled) {
        // TODO: Set the disabled state of twoPlayers and vsComputer radio buttons, and colorOne and colorTwo color pickers. 
        //       Use setDisable(true/false) for each depending on the boolean disabled parameter

    }

    // Tells the player why a color choice was rejected. Platform.runLater waits until the
    // color picker has finished handling its own event before opening the dialog.
    // This method is done for you
    private void showColorWarning() {
        Platform.runLater(() -> showMessage("The two players cannot use the same color. "
                + "The previous color was restored."));
    }

    // Shows a message in an information Alert. Every error, win, and draw message goes through here.
    private void showMessage(String message) {
        // TODO: Create a new Alert of type AlertType.INFORMATION and set the headerText to null
        
        // TODO: Set the alert's contentText to message and call showAndWait() on the alert to display it

    }

    /**
     * Program entry point. launch() starts JavaFX, which creates the app and then calls start().
     */
    public static void main(String[] args) {
        // TODO: Set the entry point. All main has to do is call launch() and pass in args as an argument

    }
}
