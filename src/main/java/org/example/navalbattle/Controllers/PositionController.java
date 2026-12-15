package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import org.example.navalbattle.Models.*;
import org.example.navalbattle.Views.GameView;
import org.example.navalbattle.Views.PositionView;
import org.example.navalbattle.Views.ShipShape;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.io.IOException;
import java.util.ArrayList;



public class PositionController {
    private PositionView positionView;

    @FXML private StackPane aircraftCarrierPane;
    @FXML private StackPane submarinePane;
    @FXML private StackPane destroyerPane;
    @FXML private StackPane frigatePane;

    @FXML private Label AmountFrigateLabel;
    @FXML private Label amountAircraftLabel;
    @FXML private Label amountDestroyerLabel;
    @FXML private Label amountSubmarineLabel;

    @FXML private TextArea positionsArea;

    @FXML private Button continueBattleButton;
    @FXML private Button exitButton;
    @FXML private Button helpButtom;

    @FXML private VBox shipList;
    @FXML private GridPane positionGrid;

    private static final int CELL_SIZE = 40;

    private IAlertBox alertBox = new AlertBox();

    private Player player;
    private Board board;
    private Ship selectedShip;
    private ArrayList<Ship> fleet;
    private ShipShape previewShape;
    private int previewRow = -1;
    private int previewColumn = -1;



    // =========== Show View ==========
    @FXML
    public void setPositionView(PositionView positionView) {
        this.positionView = positionView;
    }


    public void showGameView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new GameView().load());
    }


    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }



    @FXML
    public void initialize() {
        continueBattleButton.setDisable(true);
        positionGrid.setFocusTraversable(true);
        positionGrid.setOnKeyPressed(event -> handleKeyPressed(event));
        continueBattleButton.setOnAction(event -> continueBattle());
    }


    public void setPlayer(Player player) {
        System.out.println("SET PLAYER EXECUTED");
        this.player = player;
        this.board = player.getPositionBoard();

        createFleet();
        drawBoard();
        showAvailableShips();
        updateShipAmounts();

        positionGrid.requestFocus();
    }





    // ========== About fleet ==========
    private void createFleet() {
        fleet = new ArrayList<Ship>();

        fleet.add(new Ship("Aircraft Carrier", 4));

        for (int i = 0; i < 2; i++) {
            fleet.add(new Ship("Submarine", 3));
        }

        for (int i = 0; i < 3; i++) {
            fleet.add(new Ship("Destroyer", 2));
        }

        for (int i = 0; i < 4; i++) {
            fleet.add(new Ship("Frigate", 1));
        }
    }



    private void showAvailableShips() {
        showShipType(aircraftCarrierPane, "aircraft");
        showShipType(submarinePane, "submarine");
        showShipType(destroyerPane, "destroyer");
        showShipType(frigatePane, "frigate");
    }


    private void showShipType(StackPane pane, String shipName) {
        pane.getChildren().clear();

        Ship availableShip = null;

        for (int i = 0; i < fleet.size(); i++) {
            Ship ship = fleet.get(i);

            if (ship.getName().toLowerCase().contains(shipName)) {
                availableShip = ship;
                break;
            }
        }

        if (availableShip == null) {
            pane.setDisable(true);
            return;
        }

        pane.setDisable(false);

        ShipShape shipShape = new ShipShape(availableShip, 15);
        shipShape.setMouseTransparent(true);

        pane.getChildren().add(shipShape);
        System.out.println("Drawing: " + availableShip.getName());
        System.out.println("Children: " + pane.getChildren().size());

        Ship selectedAvailableShip = availableShip;

        pane.setOnMouseClicked(event -> {
            selectShip(selectedAvailableShip);
        });
    }


    private StackPane getShipPane(Ship ship) {
        String shipName = ship.getName().toLowerCase();

        if (shipName.contains("aircraft")) {
            return aircraftCarrierPane;
        }

        if (shipName.contains("submarine")) {
            return submarinePane;
        }

        if (shipName.contains("destroyer")) {
            return destroyerPane;
        }

        return frigatePane;
    }



    private void selectShip(Ship ship) {
        removeShipPreview();
        previewRow = -1;
        previewColumn = -1;
        selectedShip = ship;

        positionsArea.appendText(
                "Selected: " + ship.getName() + "\n"
        );

        positionGrid.requestFocus();
    }



    private void updateShipAmounts() {
        int aircraftCount = 0;
        int submarineCount = 0;
        int destroyerCount = 0;
        int frigateCount = 0;

        for (int i = 0; i < fleet.size(); i++) {
            Ship ship = fleet.get(i);

            switch (ship.getName()) {
                case "Aircraft Carrier":
                    aircraftCount++;
                    break;
                case "Submarine":
                    submarineCount++;
                    break;
                case "Destroyer":
                    destroyerCount++;
                    break;
                case "Frigate":
                    frigateCount++;
                    break;
            }
        }

        amountAircraftLabel.setText("x" + aircraftCount);
        amountSubmarineLabel.setText("x" + submarineCount);
        amountDestroyerLabel.setText("x" + destroyerCount);
        AmountFrigateLabel.setText("x" + frigateCount);
    }





    // ========== About orientation ==========
    private void handleKeyPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.R) {
            rotateSelectedShip();
            event.consume();
        }
    }

    private void rotateSelectedShip() {
        if (selectedShip == null || selectedShip.isPlaced()) {
            return;
        }

        int row = previewRow;
        int column = previewColumn;

        removeShipPreview();
        selectedShip.rotate();

        if (row >= 0 && column >= 0) {
            showShipPreview(row, column);
        }
    }






    // ========== About board ==========
    private void drawBoard() {
        positionGrid.getChildren().clear();

        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {

                StackPane cell = new StackPane();

                Rectangle background = new Rectangle(
                        CELL_SIZE,
                        CELL_SIZE
                );

                background.setFill(Color.LIGHTBLUE);
                background.setStroke(Color.BLACK);

                cell.getChildren().add(background);

                int selectedRow = row;
                int selectedColumn = column;

                cell.setOnMouseClicked(event -> {
                    placeSelectedShip(selectedRow, selectedColumn);
                    positionGrid.requestFocus();
                });

                cell.setOnMouseEntered(event -> showShipPreview(selectedRow, selectedColumn));
                cell.setOnMouseExited(event -> removeShipPreview());

                positionGrid.add(cell, column, row);
            }
        }
    }



    private void showShipPreview(int row, int column) {
        removeShipPreview();

        if (selectedShip == null || selectedShip.isPlaced()) {
            return;
        }

        previewRow = row;
        previewColumn = column;

        selectedShip.place(row, column, selectedShip.getOrientation());

        boolean valid = board.canPlaceShip(selectedShip);

        selectedShip.unplace();

        if (!valid) {
            return;
        }

        previewShape = new ShipShape(selectedShip, CELL_SIZE);
        previewShape.setOpacity(0.5);
        previewShape.setMouseTransparent(true);

        positionGrid.add(previewShape, column, row);

        if (selectedShip.getOrientation() == Orientation.HORIZONTAL) {
            GridPane.setColumnSpan(previewShape, selectedShip.getSize());
        } else {
            GridPane.setRowSpan(previewShape, selectedShip.getSize());
        }
    }

    private void removeShipPreview() {
        if (previewShape != null) {
            positionGrid.getChildren().remove(previewShape);
            previewShape = null;
        }
        previewRow = -1;
        previewColumn = -1;
    }



    private void placeSelectedShip(int row, int column) {
        removeShipPreview();
        if (selectedShip == null) {
            positionsArea.appendText("Select a ship first.\n");
            return;
        }

        selectedShip.place(
                row,
                column,
                selectedShip.getOrientation()
        );

        if (!board.placeShip(selectedShip)) {
            selectedShip.unplace();

            positionsArea.appendText(
                    "Invalid position. Try another cell.\n"
            );

            return;
        }

        drawShip(selectedShip);

        fleet.remove(selectedShip);
        selectedShip = null;

        showAvailableShips();
        updateShipAmounts();

        positionsArea.appendText("Ship placed successfully.\n");

        if (player.placeFleet()) {
            positionsArea.appendText("Fleet completed.\n");
            continueBattleButton.setDisable(false);
        }
    }



    private void drawShip(Ship ship) {
        ShipShape shipShape = new ShipShape(ship, CELL_SIZE);

        shipShape.setMouseTransparent(true);

        int columnSpan = 1;
        int rowSpan = 1;

        if (ship.getOrientation() == Orientation.HORIZONTAL) {
            columnSpan = ship.getSize();
        } else {
            rowSpan = ship.getSize();
        }

        positionGrid.add(
                shipShape,
                ship.getStartColumn(),
                ship.getStartRow(),
                columnSpan,
                rowSpan
        );
    }






    // ========== About game continuation ==========
    private void continueBattle() {
        if (!player.placeFleet()) {
            positionsArea.appendText("Place all ships first.\n");
            return;
        }

        positionGrid.setDisable(true);
        shipList.setDisable(true);
        continueBattleButton.setDisable(true);

        positionsArea.appendText("Fleet ready.\n");
    }
}
