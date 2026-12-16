package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import org.example.navalbattle.Models.*;
import org.example.navalbattle.Views.FinalView;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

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
    private boolean gameResultShown;


    IAlertBox alertBox = new AlertBox();
    private Player player;
    private Game game;

    private Board positionBoard;

    private static final String SHIP_COLOR = "#334155";
    private static final String SHIP_BORDER_COLOR = "#000000";
    private static final int SHIP_CORNER_RADIUS = 10;



    public void setPlayer(Player player) {
        this.player = player;
        this.positionBoard = player.getPositionBoard();

        drawPlayerFleet();
    }


    public void setGame(Game game) {
        this.game = game;
        this.player = game.getPlayer();
        this.positionBoard = player.getPositionBoard();
        machineTurnDelay = new PauseTransition(Duration.seconds(0.7));

        gameResultShown = false;

        drawPlayerFleet();
        configureMainBoardClicks();
        updateTurnLabel();
    }


    private void configureMainBoardClicks() {
        for (Node node : mainGrid.getChildren()) {
            StackPane cell = (StackPane) node;

            Integer row = GridPane.getRowIndex(cell);
            Integer column = GridPane.getColumnIndex(cell);

            if (row == null) {
                row = 0;
            }

            if (column == null) {
                column = 0;
            }

            int cellRow = row;
            int cellColumn = column;

            cell.setOnMouseClicked(event -> handleShot(cell, cellRow, cellColumn));
        }
    }


    private void handleShot(StackPane cell, int row, int column) {
        try {
            ShotResult result = game.playerShoot(row, column);

            showShotResult(cell, result);
            updateTurnLabel();

            if (game.getCurrentPlayer() == game.getMachine()) {
                playMachineTurn();
            }

        } catch (InvalidShot exception) {
            actionsField.appendText(exception.getMessage() + "\n");
        }
    }

    private void showShotResult(StackPane cell, ShotResult result) {
        Label marker = new Label();

        if (result == ShotResult.WATER) {
            marker.setText("X");
            cell.setStyle("-fx-background-color: #93c5fd;");
        } else if (result == ShotResult.HIT) {
            marker.setText("/");
            cell.setStyle("-fx-background-color: #fbbf24;");
        } else if (result == ShotResult.SUNK) {
            marker.setText("S");
            cell.setStyle("-fx-background-color: #ef4444;");
        }

        cell.getChildren().clear();
        cell.getChildren().add(marker);
    }



    private void drawPlayerFleet() {
        for (Ship ship : positionBoard.getShips()) {
            if (!ship.isPlaced()) {
                continue;
            }

            for (ShipComponent component : ship.getComponents()) {
                int row = component.getRow();
                int column = component.getColumn();

                StackPane cell = getCellPane(row, column, positionGrid);

                if (cell != null) {
                    int componentIndex = ship.getComponents().indexOf(component);
                    cell.setStyle(getShipCellStyle(ship, componentIndex));
                }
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



    private StackPane getCellPane(int row, int column, GridPane grid) {
        for (Node node : grid.getChildren()) {
            Integer nodeRow = GridPane.getRowIndex(node);
            Integer nodeColumn = GridPane.getColumnIndex(node);

            if (nodeRow == null) {
                nodeRow = 0;
            }

            if (nodeColumn == null) {
                nodeColumn = 0;
            }

            if (nodeRow == row && nodeColumn == column) {
                return (StackPane) node;
            }
        }

        return null;
    }


    private void updateTurnLabel() {
        if (game.isFinished()) {
            turnLabel.setText("End");

            if (!gameResultShown) {
                if (game.getWinner() == player) {
                    actionsField.appendText("Winner: You\n");
                } else {
                    actionsField.appendText("Winner: Bot\n");
                }

                gameResultShown = true;
            }

            return;
        }

        if (game.getCurrentPlayer() == player) {
            turnLabel.setText("You");
        } else {
            turnLabel.setText("Bot");
        }
    }



    private void playMachineTurn() {
        if (game.isFinished()) {
            updateTurnLabel();
            return;
        }

        if (game.getCurrentPlayer() != game.getMachine()) {
            updateTurnLabel();
            return;
        }

        machineTurnDelay.setOnFinished(event -> executeMachineShot());
        machineTurnDelay.play();
    }


    private void executeMachineShot() {
        try {
            ShotResult result = game.machineShoot();

            Cell target = game.getMachine().getLastTarget();

            StackPane cell = getCellPane(
                    target.getRow(),
                    target.getColumn(),
                    positionGrid
            );

            showShotResult(cell, result);
            updateTurnLabel();

            if (!game.isFinished() && game.getCurrentPlayer() == game.getMachine()) {
                playMachineTurn();
            }

        } catch (InvalidShot exception) {
            actionsField.appendText(exception.getMessage() + "\n");
        }
    }



    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }


    public void showFinalView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new FinalView().load());
    }
}