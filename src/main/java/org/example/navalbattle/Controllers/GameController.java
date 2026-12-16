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


    IAlertBox alertBox = new AlertBox();
    private Player player;
    private Board positionBoard;

    private static final String SHIP_COLOR = "#334155";
    private static final String SHIP_BORDER_COLOR = "#000000";
    private static final int SHIP_CORNER_RADIUS = 10;



    public void setPlayer(Player player) {
        this.player = player;
        this.positionBoard = player.getPositionBoard();

        drawPlayerFleet();
    }



    public void showFinalView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new FinalView().load());
    }



    private void drawPlayerFleet() {
        for (Ship ship : positionBoard.getShips()) {
            if (!ship.isPlaced()) {
                continue;
            }

            for (ShipComponent component : ship.getComponents()) {
                int row = component.getRow();
                int column = component.getColumn();

                StackPane cell = getCellPane(row, column);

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



    private StackPane getCellPane(int row, int column) {
        for (Node node : positionGrid.getChildren()) {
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



    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }
}