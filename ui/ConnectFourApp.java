package ui;

import java.util.Optional;
import java.util.Random;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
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
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.BestScore;
import model.Board;
import model.ComputerStrategy;
import model.Disc;
import model.Player;
public class ConnectFourApp extends Application {

    private final GridPane grid = new GridPane();
    private final Label titleLabel = new Label();
    private final Label movesLabel = new Label();
    private final Label statusLabel = new Label();
    private final Label winTallyLabel = new Label("Player 1: 0 | Player 2: 0");
    private int playerOneWins = 0;
    private int playerTwoWins = 0;
    private final ColorPicker colorOne = new ColorPicker();
    private final ColorPicker colorTwo = new ColorPicker();
    private final ToggleGroup modeGroup = new ToggleGroup();
    private final RadioButton twoPlayers = new RadioButton("Two players");
    private final RadioButton vsComputer = new RadioButton("Play the computer");

    private Board board;
    private CellView[][] cells;
    private Player playerOne;
    private Player playerTwo;
    private Player current;
    private ComputerStrategy computer;

    private Color lastColorOne = Color.RED;
    private Color lastColorTwo = Color.GOLD;

    private final BestScore bestScore = new BestScore("", Integer.MAX_VALUE);
    private boolean animating = false;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0F172A;"  + "-fx-font-family: 'Segoe UI';");
        root.setPadding(new Insets(10));
        root.setTop(buildStatusBar());
        root.setRight(buildSettingsPanel());

        root.setCenter(grid);

        grid.setHgap(4); // horizontal gap between cells
        grid.setVgap(4); // vertical gap between cells
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.CENTER); // keep the board in the middle of the blue area
        grid.setStyle("-fx-background-color: #253858;" +"-fx-background-radius: 22;" +"-fx-effect: dropshadow(gaussian, black, 20, 0.2, 0, 5);");
        BorderPane.setMargin(grid, new Insets(10));

        newGame(); // creates the first board
        Scene scene = new Scene(root, 860, 640);
        root.lookupAll(".button").forEach(button ->{
            button.setStyle("-fx-background-color: #334155;" +"-fx-text-fill: white;" 
            +"-fx-background-radius: 10;" +"-fx-padding: 10 20;" +"-fx-font-weight: bold;" +"-fx-cursor: hand;");

        });
        root.lookupAll(".radio-button").forEach(radioButton -> {
            radioButton.setStyle("-fx-text-fill: white;" );
        });
        scene.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case DIGIT1:
                    handleColumnClick(0);
                    break;
                case DIGIT2:
                    handleColumnClick(1);
                    break;
                case DIGIT3:
                    handleColumnClick(2);
                    break;
                case DIGIT4:
                    handleColumnClick(3);
                    break;
                case DIGIT5:
                    handleColumnClick(4);
                    break;
                case DIGIT6:
                    handleColumnClick(5);
                    break;
                case DIGIT7:

                    handleColumnClick(6);
                    break;
                default: return;
            }
            event.consume();
        });
        stage.setScene(scene);
        stage.setTitle("Connect Four");

        stage.show();
    }

    private VBox buildStatusBar() {
        titleLabel.setFont(Font.font(24));
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        movesLabel.setStyle("-fx-text-fill: #94A3B8;");
        winTallyLabel.setStyle(  "-fx-background-color: #1E293B;" +"-fx-text-fill: white;" +
         "-fx-padding: 12;"+"-fx-background-radius: 10;" +"-fx-font-size: 16px;" +"-fx-font-weight: bold;");


        VBox bar = new VBox(8, titleLabel, movesLabel, statusLabel, winTallyLabel);
        bar.setPadding(new Insets(0, 0, 10, 0));

        return bar;
    }

    private VBox buildSettingsPanel() {
        Label modeLabel = new Label("Game mode");
        twoPlayers.setToggleGroup(modeGroup);
        vsComputer.setToggleGroup(modeGroup);
        twoPlayers.setSelected(true);

        twoPlayers.setOnAction(event -> newGame());
        vsComputer.setOnAction(event -> newGame());

        Label colorLabel = new Label("Disc colors");
        colorOne.setValue(lastColorOne);
        colorTwo.setValue(lastColorTwo);

        colorOne.setTooltip(new Tooltip("Choose Player 1's color"));
        colorTwo.setTooltip(new Tooltip("Choose Player 2's color"));

        colorOne.setOnAction(event -> {
            if (colorOne.getValue().equals(colorTwo.getValue())) {
                showColorWarning();
                colorOne.setValue(lastColorOne);
            } else {
                lastColorOne = colorOne.getValue();
            }
            refresh();

        });
        colorTwo.setOnAction(event -> {
            if (colorTwo.getValue().equals(colorOne.getValue())) {
                showColorWarning();
                colorTwo.setValue(lastColorTwo);
            } else {
                lastColorTwo = colorTwo.getValue();
            }
            refresh();

        });

        Button newGameButton = new Button("New Game");
        Button undoButton = new Button("Undo");
        undoButton.setTooltip(new Tooltip("Undo the last move"));
        undoButton.setOnAction(event -> undoMove());
        newGameButton.setTooltip(new Tooltip("Start a new game"));
        newGameButton.setOnAction(event -> {
            if (animating) {
                return;
            }

            if (board.getMoves() > 0 && !board.isGameOver()) {
                Alert gameInProgressAlert = new Alert(Alert.AlertType.CONFIRMATION);

                gameInProgressAlert.setTitle("New Game");
                gameInProgressAlert.setHeaderText("A game is currently in progress");
                gameInProgressAlert.setContentText("Are you sure you want to start a new game?");
                Optional<ButtonType> result = gameInProgressAlert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    newGame();
                }
            } else {
                newGame();
            }

        });

        Button howToPlayButton = new Button("How to Play");
        howToPlayButton.setTooltip(new Tooltip("Show the rules of Connect Four"));
        howToPlayButton.setOnAction(event -> {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("How to play");
            alert.setHeaderText(null);
            alert.setContentText("Players take turns dropping into columns.\n"
                    + "Connect four discs horizontally, vertically or diagonally to win. \n"
                    + "If the board fills with no winner, the game is draw.");
            alert.showAndWait();

        });

        Button bestScoreButton = new Button("Best Score");
        bestScoreButton.setTooltip(new Tooltip("Show the fastest win of this session"));
        bestScoreButton.setOnAction(event -> {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Best Score");
            alert.setHeaderText(null);

            if (bestScore.getNumMoves() == Integer.MAX_VALUE) {
                alert.setContentText("No Winner Yet!!");
            } else {
                alert.setContentText(bestScore.getPlayerName() + " Won in " + bestScore.getNumMoves() + " moves");
            }
            alert.showAndWait();
        });

        VBox panel = new VBox(10, modeLabel, twoPlayers, vsComputer,
                colorLabel, colorOne, colorTwo,
                newGameButton, undoButton, howToPlayButton, bestScoreButton);
        panel.setPadding(new Insets(10));
        return panel;
    }

    private void newGame() {
        if (animating) {
            return;
        }

        board = new Board();
        boolean againstComputer = vsComputer.isSelected();
        playerOne = new Player("Player 1", Disc.PLAYER_ONE, false);
        if (againstComputer) {
            playerTwo = new Player("Computer", Disc.PLAYER_TWO, true);

        } else {
            playerTwo = new Player("Player 2", Disc.PLAYER_TWO, false);
        }

        computer = new ComputerStrategy(new Random());
        current = playerOne;
        titleLabel.setText(playerOne.getName() + " vs " + playerTwo.getName());
        movesLabel.textProperty().bind(Bindings.concat("Moves: ", board.movesProperty()));

        grid.getChildren().clear();
        cells = new CellView[Board.ROWS][Board.COLS];
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {
                CellView cell = new CellView(r, c);
                final int col = c;
                final int row = r;

                cell.setOnMouseClicked(event -> handleColumnClick(col));
                cell.setOnMouseEntered(event -> handleColumnEnter(col));
                cell.setOnMouseExited(event -> handleColumnExit(col));

                cells[r][c] = cell;
                grid.add(cell, c, r);

            }
        }

        setSettingsDisabled(false);

        refresh();
    }

    private void handleColumnExit(int col) {
        if (!animating) {
            refresh();
        }

    }

    private void undoMove() {
        if (animating) {
            return;
        }

        if (board.getMoves() == 0) {
            showMessage("There are no moves to undo.");
            return;
        }
        if (!board.findWinningCells().isEmpty()) {
            if (current == playerOne) {
                playerOneWins--;
            } else {
                playerTwoWins--;
            }
            updateWinTally();
            
        }

        if (vsComputer.isSelected()) {
            board.undoLastMove();

            if (board.getMoves() % 2 == 1) {
                board.undoLastMove();
            }

            current = playerOne;

        } else {

            board.undoLastMove();
            current = (board.getMoves() % 2 == 0) ? playerOne : playerTwo;
        }

        setSettingsDisabled(board.getMoves() > 0);
        refresh();
    }

    private void handleColumnClick(int col) {
        if (animating || board.isGameOver() || current.isComputer()) {
            return;
        }

        if (board.isColumnFull(col)) {
            showMessage("That column is full. Pick another column.");
            return;
        }

        animateDisc(col);
    }

    private void animateDisc(int col) {
        if (animating || board.isGameOver() || board.isColumnFull(col)) {
            return;
        }

        animating = true;
        setSettingsDisabled(true);

        Disc disc = current.getDisc();
        Color color = colorFor(disc);

        int landingRow = Board.ROWS - 1;

        while (landingRow >= 0 && board.getDisc(landingRow, col) != Disc.EMPTY) {
            landingRow--;
        }

        final int targetRow = landingRow;

        Timeline timeline = new Timeline();

        for (int row = 0; row <= targetRow; row++) {
            final int currentRow = row;

            KeyFrame frame = new KeyFrame(Duration.millis((row + 1) * 80), event -> {
                refresh();
                cells[currentRow][col].showDisc(color);
            });
            timeline.getKeyFrames().add(frame);
        }

        timeline.setOnFinished(event -> {

            animating = false;
            playColumn(col);
            if (!board.isGameOver() && current.isComputer()) {
                animating = true;
                statusLabel.setText("Computer is thinking...");

                PauseTransition pause = new PauseTransition(Duration.millis(500));
                pause.setOnFinished(e -> {
                    animating = false;
                    animateDisc(computer.chooseColumn(board));
                });
                pause.play();
            }
        });
        timeline.play();
    }

    private void playColumn(int col) {
        board.dropDisc(col, current.getDisc());
        setSettingsDisabled(true);
        boolean won = !board.findWinningCells().isEmpty();
        if (!won && !board.isGameOver()) {
            if (current == playerOne) {
                current = playerTwo;
            } else {
                current = playerOne;
            }
        }
        refresh();
        if (won) {
            if (current == playerOne) {
                playerOneWins++;
            } else {
                playerTwoWins++;
            }
            updateWinTally();
            Platform.runLater(() -> announceWin());
            System.out.println("WIN DETECTED: " + current.getName());
        } else if (board.isGameOver()) {
            showMessage("Game over: Draw");
        }

    }
private void updateWinTally() {
        winTallyLabel.setText("Player 1: " + playerOneWins + " | Player 2: " + playerTwoWins);
    }
    private void announceWin() {
        if (current.isComputer()) {
            String name = current.getName();

            if (board.getMoves() < bestScore.getNumMoves()) {
                bestScore.setPlayerName(name);
                bestScore.setNumMoves(board.getMoves());
            }

            showMessage("The computer won in " + board.getMoves() + " Moves! " );
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Winner");
        dialog.setHeaderText(current.getName() + " won in " + board.getMoves() + " Moves!");
        dialog.setContentText("Name:");
        Optional<String> result = dialog.showAndWait();
        String name = current.getName();
        if (result.isPresent() && !result.get().trim().isEmpty()) {
            name = result.get().trim();
        }
        if (board.getMoves() < bestScore.getNumMoves()) {
            bestScore.setPlayerName(name);
            bestScore.setNumMoves(board.getMoves());
        }
        showMessage(name + " Wins in " + board.getMoves() + " Moves! ");
    }

    private void handleColumnEnter(int col) {
        if (animating) {
            return;
        }

        refresh();

        if (board.isGameOver() || current.isComputer()) {
            return;
        }

        for (int r = Board.ROWS - 1; r >= 0; r--) {
            if (board.getDisc(r, col) == Disc.EMPTY) {
                cells[r][col].showPreview(colorFor(current.getDisc()));
                break;
            }
        }
    }

    private void refresh() {
        if (board == null) {
            return; // Since this can be called before the first game
        }
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLS; c++) {

                Disc disc = board.getDisc(r, c);
                if (disc == Disc.EMPTY) {
                    cells[r][c].clear();
                } else {
                    cells[r][c].showDisc(colorFor(disc));
                }

            }
        }

        if (!board.isGameOver()) {
            statusLabel.setText(current.getName() + "'s turn");

        } else if (board.findWinningCells().isEmpty()) {
            statusLabel.setText("Game over: Draw");

        } else {

            statusLabel.setText("Game over: " + current.getName() + " won");
        }

        for (int[] cell : board.findWinningCells()) {
            cells[cell[0]][cell[1]].highlight();

        }
    }

    private Color colorFor(Disc disc) {
        if (disc == Disc.PLAYER_ONE) {
            return colorOne.getValue();

        } else {
            return colorTwo.getValue();
        }
    }

    private void setSettingsDisabled(boolean disabled) {
        twoPlayers.setDisable(disabled);
        vsComputer.setDisable(disabled);
        colorOne.setDisable(disabled);
        colorTwo.setDisable(disabled);
    }

    private void showColorWarning() {
        Platform.runLater(() -> showMessage("The two players cannot use the same color. "
                + "The previous color was restored."));
    }

    private void showMessage(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();

    }

    public static void main(String[] args) {
        launch(args);

    }
}
