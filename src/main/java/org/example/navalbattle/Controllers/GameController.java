package org.example.navalbattle.Controllers;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Cell;
import org.example.navalbattle.Models.CellState;
import org.example.navalbattle.Models.Game;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Models.InvalidShot;
import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Models.Ship;
import org.example.navalbattle.Models.ShipComponent;
import org.example.navalbattle.Models.ShotResult;
import org.example.navalbattle.Saved.SavedGame;
import org.example.navalbattle.Views.BoardView;
import org.example.navalbattle.Views.FinalView;


import java.io.IOException;




public class GameController {
    @FXML private Button exitButton;
    @FXML private Button helpButtom;

    @FXML private Label remainingBotLabel;
    @FXML private Label remainingPlayerLabel;
    @FXML private Label turnLabel;

    @FXML private TextArea actionsField;

    @FXML private GridPane mainGrid;
    @FXML private GridPane positionGrid;

    private PauseTransition machineTurnDelay;
    private final IAlertBox alertBox = new AlertBox();
    private boolean gameResultShown;
    private Player player;
    private Game game;
    private Board positionBoard;
    private static final int TOTAL_SHIPS = 10;
    private static final String SHIP_COLOR = "#334155";
    private static final String SHIP_BORDER_COLOR = "#000000";
    private static final int SHIP_CORNER_RADIUS = 10;
    private final SavedGame savedGame = new SavedGame();



    public void setPlayer(Player player) {
        this.player = player;
        this.positionBoard = player.getPositionBoard();

        drawPlayerFleet();
        updateRemainingShips();
    }



    public void setGame(Game game) {
        this.game = game;
        this.player = game.getPlayer();

        this.positionBoard = player.getPositionBoard();

        machineTurnDelay = new PauseTransition(Duration.seconds(0.7));

        machineTurnDelay.setOnFinished(event -> executeMachineShot());

        gameResultShown = false;

        drawPlayerFleet();
        restoreBoards();                // NEW
        configureMainBoardClicks();

        updateRemainingShips();
        updateTurnLabel();
        saveProgress();                 // NEW
        playMachineTurn();              // NEW
    }






    // ========== Player actions ==========
    private void configureMainBoardClicks() {
        for (Node node : mainGrid.getChildren()) {
            if (!(node instanceof StackPane)) {
                continue;
            }
            StackPane cell = (StackPane) node;

            Integer row = GridPane.getRowIndex(cell);
            Integer column = GridPane.getColumnIndex(cell);

            int cellRow = row == null ? 0 : row;
            int cellColumn = column == null ? 0 : column;
            cell.setOnMouseClicked(event ->
                    handleShot(cell, cellRow, cellColumn)
            );
        }
    }



    private void handleShot(StackPane cell, int row, int column) {
        try {
            ShotResult result = game.playerShoot(row, column);

            saveProgress();

            BoardView.showShotResult(cell, result, true);
            updateRemainingShips();
            updateTurnLabel();

            if (result == ShotResult.SUNK) {
                updateSunkShip(game.getMachine(), mainGrid);
            }

            if (!game.isFinished()
                    && game.getCurrentPlayer() == game.getMachine()) {
                playMachineTurn();
            }

        } catch (InvalidShot exception) {
            actionsField.appendText(exception.getMessage() + "\n");
        }
    }






    // ========== Player fleet visualization ==========
    private void drawPlayerFleet() {
        for (Ship ship : positionBoard.getShips()) {

            if (!ship.isPlaced()) {
                continue;
            }
            int componentIndex = 0;

            for (ShipComponent component : ship.getComponents()) {
                int row = component.getRow();
                int column = component.getColumn();
                StackPane cell = getCellPane(row, column, positionGrid);

                if (cell != null) {
                    cell.setStyle(
                            getShipCellStyle(ship, componentIndex)
                    );
                }
                componentIndex++;
            }
        }
    }



    private String getShipCellStyle(Ship ship, int componentIndex) {
        int shipSize = ship.getSize();
        int radius = SHIP_CORNER_RADIUS;

        String cornerRadius;

        if (shipSize == 1) {
            cornerRadius = radius + " " + radius + " " + radius + " " + radius;
        } else if (ship.getOrientation() == Orientation.HORIZONTAL) {
            if (componentIndex == 0) {
                cornerRadius = radius + " 0 0 " + radius;
            } else if (componentIndex == shipSize - 1) {
                cornerRadius = "0 " + radius + " " + radius + " 0";
            } else {
                cornerRadius = "0";
            }
        } else {
            if (componentIndex == 0) {
                cornerRadius = radius + " " + radius + " 0 0";
            } else if (componentIndex == shipSize - 1) {
                cornerRadius = "0 0 " + radius + " " + radius;
            } else {
                cornerRadius = "0";
            }
        }

        return "-fx-background-color: " + SHIP_COLOR + ";" +
                "-fx-background-radius: " + cornerRadius + ";" +
                "-fx-border-color: " + SHIP_BORDER_COLOR + ";" +
                "-fx-border-radius: " + cornerRadius + ";";
    }



    private void updateSunkShip(Player target, GridPane grid) {
        for (Ship ship : target.getPositionBoard().getShips()) {
            if (!ship.isSunk()) {
                continue;
            }

            for (ShipComponent component : ship.getComponents()) {
                StackPane cell = getCellPane(
                        component.getRow(),
                        component.getColumn(),
                        grid
                );

                if (cell != null) {
                    BoardView.showShotResult(cell, ShotResult.SUNK, false);
                }
            }
        }
    }






    // ========== Restore saved game ==========
    private void restoreBoard(Board board, GridPane grid, boolean isMainBoard) {   // NEW
        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {
                CellState state = board.getCell(row, column).getState();
                StackPane pane = getCellPane(row, column, grid);

                if (state == CellState.WATER) {
                    BoardView.showShotResult(pane, ShotResult.WATER, isMainBoard);
                } else if (state == CellState.HIT) {
                    BoardView.showShotResult(pane, ShotResult.HIT, isMainBoard);
                } else if (state == CellState.SUNK) {
                    BoardView.showShotResult(pane, ShotResult.SUNK, isMainBoard);
                }
            }
        }
    }



    private void restoreBoards() {                                                  // NEW
        restoreBoard(positionBoard, positionGrid, false);
        restoreBoard(game.getMachine().getPositionBoard(), mainGrid, true);

        updateSunkShip(player, positionGrid);
        updateSunkShip(game.getMachine(), mainGrid);
    }






    // ========== Board utilities ==========
    private StackPane getCellPane(int row, int column, GridPane grid) {
        for (Node node : grid.getChildren()) {
            Integer nodeRow = GridPane.getRowIndex(node);
            Integer nodeColumn = GridPane.getColumnIndex(node);

            int currentRow = nodeRow == null ? 0 : nodeRow;
            int currentColumn = nodeColumn == null ? 0 : nodeColumn;

            if (currentRow == row && currentColumn == column
                    && node instanceof StackPane) {

                return (StackPane) node;
            }
        }
        return null;
    }





    // ========== Game information ==========
    private void updateRemainingShips() {
        if (player == null || game == null) {
            return;
        }
        Machine machine = game.getMachine();

        int playerRemaining = TOTAL_SHIPS - player.getSunkShipsCount();
        int machineRemaining = TOTAL_SHIPS - machine.getSunkShipsCount();

        remainingPlayerLabel.setText(String.valueOf(playerRemaining));
        remainingBotLabel.setText(String.valueOf(machineRemaining));
    }



    private void updateTurnLabel() {
        if (game.isFinished()) {
            turnLabel.setText("End");

            if (!gameResultShown) {
                gameResultShown = true;

                PauseTransition delay = new PauseTransition(
                        Duration.seconds(3)
                );

                delay.setOnFinished(event -> {
                    try {
                        showFinalView();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });

                delay.play();
            }

            updateBoardInteraction();
            return;
        }

        if (game.getCurrentPlayer() == player) {
            turnLabel.setText(player.getNickname());
        } else {
            turnLabel.setText("Bot");
        }

        updateBoardInteraction();
    }



    private void updateBoardInteraction() {
        boolean playerTurn = (!game.isFinished() && game.getCurrentPlayer() == player);
        for (Node node : mainGrid.getChildren()) {
            node.setMouseTransparent(!playerTurn);
        }
    }






    // ========== Machine turn ==========
    private void playMachineTurn() {
        if (game.isFinished()) {
            updateTurnLabel();
            return;
        }

        if (game.getCurrentPlayer() != game.getMachine()) {
            updateTurnLabel();
            return;
        }
        updateTurnLabel();
        machineTurnDelay.playFromStart();
    }



    private void executeMachineShot() {
        if (game.isFinished()) {
            updateTurnLabel();
            return;
        }

        if (game.getCurrentPlayer() != game.getMachine()) {
            updateTurnLabel();
            return;
        }

        try {
            ShotResult result = game.machineShoot();

            saveProgress();

            Cell target = game.getMachine().getLastTarget();

            StackPane cell = getCellPane(
                    target.getRow(),
                    target.getColumn(),
                    positionGrid
            );

            if (result == ShotResult.SUNK) {
                updateSunkShip(player, positionGrid);
            }

            if (cell != null) {
                BoardView.showShotResult(cell, result, false);
            }

            updateRemainingShips();
            updateTurnLabel();

            if (!game.isFinished()
                    && game.getCurrentPlayer() == game.getMachine()) {
                playMachineTurn();
            }

        } catch (InvalidShot exception) {
            actionsField.appendText(exception.getMessage() + "\n");
            updateTurnLabel();
        }
    }





    // ========== Save Game ==========
    private void saveProgress() {
        try {
            savedGame.save(game);
        } catch (IOException exception) {
            actionsField.appendText(
                    "Error saving game: " + exception.getMessage() + "\n"
            );
        }
    }






    // ========== idk ==========
    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        if (machineTurnDelay != null) {                 // NEW
            machineTurnDelay.stop();
        }
        new NavigatorController().exitToWelcome(event);
    }


    private void showFinalView() throws IOException {
        NavigatorController navigator = new NavigatorController();
        navigator.showFinalView(turnLabel, game, player);
    }

}