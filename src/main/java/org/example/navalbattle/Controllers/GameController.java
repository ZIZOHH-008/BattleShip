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
import org.example.navalbattle.Models.GameFacade;
import org.example.navalbattle.Models.GameOver;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Models.InvalidShot;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Models.Ship;
import org.example.navalbattle.Models.ShipComponent;
import org.example.navalbattle.Models.ShotResult;
import org.example.navalbattle.Views.BoardView;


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
    private GameFacade facade;
    private Board positionBoard;
    private static final String SHIP_COLOR = "#334155";
    private static final String SHIP_BORDER_COLOR = "#000000";
    private static final int SHIP_CORNER_RADIUS = 10;



    public void setPlayer(Player player) {
        this.player = player;
        this.positionBoard = player.getPositionBoard();

        drawPlayerFleet();
        updateRemainingShips();
    }



    public void setGame(Game game) {
        this.facade = new GameFacade(game);
        this.player = facade.getPlayer();
        this.positionBoard = player.getPositionBoard();

        prepareMachineTurn();
        drawBoards();
        refreshGameInfo();
        saveProgress();
        playMachineTurn();
    }



    private void prepareMachineTurn() {
        machineTurnDelay = new PauseTransition(Duration.seconds(0.7));
        machineTurnDelay.setOnFinished(event -> executeMachineShot());
        gameResultShown = false;
    }



    private void drawBoards() {
        drawPlayerFleet();
        restoreBoards();
        configureMainBoardClicks();
    }



    private void refreshGameInfo() {
        updateRemainingShips();
        updateTurnLabel();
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
            ShotResult result = facade.playerShoot(row, column);

            saveProgress();

            BoardView.showShotResult(cell, result, true);
            refreshGameInfo();

            if (result == ShotResult.SUNK) {
                updateSunkShip(facade.getMachine(), mainGrid);
            }

            playMachineTurn();

        } catch (InvalidShot | GameOver exception) {
            actionsField.setText(exception.getMessage());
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
    private void restoreBoard(Board board, GridPane grid, boolean isMainBoard) {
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



    private void restoreBoards() {
        restoreBoard(positionBoard, positionGrid, false);
        restoreBoard(facade.getMachine().getPositionBoard(), mainGrid, true);

        updateSunkShip(player, positionGrid);
        updateSunkShip(facade.getMachine(), mainGrid);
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
        if (facade == null) {
            return;
        }

        remainingPlayerLabel.setText(String.valueOf(facade.remainingPlayerShips()));
        remainingBotLabel.setText(String.valueOf(facade.remainingMachineShips()));
    }



    private void updateTurnLabel() {
        if (facade.isFinished()) {
            turnLabel.setText("End");
            scheduleFinalView();
            updateBoardInteraction();
            return;
        }

        if (facade.isPlayerTurn()) {
            turnLabel.setText(player.getNickname());
        } else {
            turnLabel.setText("Bot");
        }

        updateBoardInteraction();
    }



    private void scheduleFinalView() {
        if (gameResultShown) {
            return;
        }
        gameResultShown = true;

        PauseTransition delay = new PauseTransition(Duration.seconds(3));

        delay.setOnFinished(event -> {
            try {
                showFinalView();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        delay.play();
    }



    private void updateBoardInteraction() {
        boolean playerTurn = (!facade.isFinished() && facade.isPlayerTurn());
        for (Node node : mainGrid.getChildren()) {
            node.setMouseTransparent(!playerTurn);
        }
    }






    // ========== Machine turn ==========
    private void playMachineTurn() {
        if (facade.isFinished() || !facade.isMachineTurn()) {
            updateTurnLabel();
            return;
        }
        updateTurnLabel();
        machineTurnDelay.playFromStart();
    }



    private void executeMachineShot() {
        if (facade.isFinished() || !facade.isMachineTurn()) {
            updateTurnLabel();
            return;
        }

        try {
            ShotResult result = facade.machineShoot();

            saveProgress();
            showMachineShot(result);
            refreshGameInfo();
            playMachineTurn();

        } catch (InvalidShot | GameOver exception) {
            actionsField.setText(exception.getMessage());
            updateTurnLabel();
        }
    }



    private void showMachineShot(ShotResult result) {
        Cell target = facade.getMachineLastTarget();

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
    }





    // ========== Save Game ==========
    private void saveProgress() {
        try {
            facade.save();
        } catch (IOException exception) {
            actionsField.setText("Error saving game: " + exception.getMessage());
        }
    }






    // ========== Navigation ==========
    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        if (machineTurnDelay != null) {
            machineTurnDelay.stop();
        }
        new NavigatorController().exitToWelcome(event);
    }


    private void showFinalView() throws IOException {
        new NavigatorController().showFinalView(turnLabel, facade.playerWon());
    }

}