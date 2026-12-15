package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.*;
import javafx.scene.layout.Pane;
import org.example.navalbattle.Models.*;
import org.example.navalbattle.Views.GameView;
import org.example.navalbattle.Views.PositionView;
import org.example.navalbattle.Views.ShipShape;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseEvent;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.io.IOException;
import java.util.ArrayList;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;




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

    private static final int CELL_SIZE = 43;

    private IAlertBox alertBox = new AlertBox();

    private Player player;
    private Board board;
    private Ship selectedShip;
    private ArrayList<Ship> fleet;

    private ShipShape previewShape;
    private int previewRow = -1;
    private int previewColumn = -1;

    private Ship draggedShip;
    private ShipShape draggedShipShape;
    private Pane dragLayer;
    private Scene dragScene;

    private EventHandler<MouseEvent> dragHandler;
    private EventHandler<MouseEvent> releaseHandler;

    private EventHandler<KeyEvent> rotateHandler;
    private double lastSceneX;
    private double lastSceneY;





    @FXML
    public void initialize() {
        continueBattleButton.setDisable(true);
        positionGrid.setFocusTraversable(true);
        positionGrid.setOnKeyPressed(event -> handleKeyPressed(event));
        continueBattleButton.setOnAction(event -> continueBattle(event));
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






    // =========== Drag ==============0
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

        ShipShape shipShape = new ShipShape(availableShip, 30);
        shipShape.setMouseTransparent(true);
        pane.getChildren().add(shipShape);

        Ship selectedAvailableShip = availableShip;

        pane.setOnMousePressed(event -> {
            startShipDrag(selectedAvailableShip, event);
            event.consume();
        });
    }


    private void startShipDrag(Ship ship, MouseEvent event) {
        if (ship == null || ship.isPlaced()) {
            System.out.printf("We're going to fix this error later");
            return;
        }

        selectedShip = ship;
        draggedShip = ship;

        dragLayer = (Pane) positionGrid.getScene().getRoot();

        draggedShipShape = new ShipShape(ship, CELL_SIZE);
        draggedShipShape.setMouseTransparent(true);

        dragLayer.getChildren().add(draggedShipShape);

        dragHandler = dragEvent -> {
            updateDraggedShip(dragEvent);
            dragEvent.consume();
        };

        releaseHandler = releaseEvent -> {
            finishShipDrag(releaseEvent);
            releaseEvent.consume();
        };


        positionGrid.getScene().getRoot().setFocusTraversable(true);
        positionGrid.getScene().getRoot().requestFocus();

        positionGrid.getScene().addEventHandler(
                MouseEvent.MOUSE_DRAGGED,
                dragHandler
        );

        positionGrid.getScene().addEventHandler(
                MouseEvent.MOUSE_RELEASED,
                releaseHandler
        );

        updateDraggedShip(event);


        positionGrid.getScene().getRoot().setFocusTraversable(true);
        positionGrid.getScene().getRoot().requestFocus();

        dragScene = positionGrid.getScene();

        rotateHandler = keyEvent -> {
            if (keyEvent.getCode() == KeyCode.R && draggedShip != null) {
                draggedShip.rotate();

                dragLayer.getChildren().remove(draggedShipShape);

                draggedShipShape = new ShipShape(draggedShip, CELL_SIZE);
                draggedShipShape.setMouseTransparent(true);

                dragLayer.getChildren().add(draggedShipShape);

                Point2D position = dragLayer.sceneToLocal(
                        lastSceneX,
                        lastSceneY
                );

                draggedShipShape.setLayoutX(position.getX() - CELL_SIZE / 2);
                draggedShipShape.setLayoutY(position.getY() - CELL_SIZE / 2);

                keyEvent.consume();
            }
        };

        dragLayer.setFocusTraversable(true);
        dragLayer.requestFocus();

        dragScene.addEventFilter(KeyEvent.KEY_PRESSED, rotateHandler);

        positionGrid.getScene().getRoot().requestFocus();
    }


    private void updateDraggedShip(MouseEvent event) {
        Point2D position = dragLayer.sceneToLocal(
                event.getSceneX(),
                event.getSceneY()
        );

        draggedShipShape.setLayoutX(position.getX() - CELL_SIZE / 2);
        draggedShipShape.setLayoutY(position.getY() - CELL_SIZE / 2);
        lastSceneX = event.getSceneX();
        lastSceneY = event.getSceneY();
    }


    private void finishShipDrag(MouseEvent event) {
        dragScene.removeEventFilter(
                KeyEvent.KEY_PRESSED,
                rotateHandler
        );

        Point2D position = positionGrid.sceneToLocal(
                event.getSceneX(),
                event.getSceneY()
        );

        double cellWidth = positionGrid.getWidth() / board.getSize();
        double cellHeight = positionGrid.getHeight() / board.getSize();

        int row = (int) (position.getY() / cellHeight);
        int column = (int) (position.getX() / cellWidth);

        boolean insideBoard =
                position.getX() >= 0 &&
                        position.getY() >= 0 &&
                        row < board.getSize() &&
                        column < board.getSize();

        if (insideBoard) {
            placeSelectedShip(row, column);
        }

        if (draggedShipShape != null) {
            dragLayer.getChildren().remove(draggedShipShape);
            draggedShipShape = null;
        }

        if (insideBoard && selectedShip != null && !selectedShip.isPlaced()) {
            selectedShip = null;
        }


        draggedShipShape = null;
        draggedShip = null;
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

                background.setMouseTransparent(true);
                background.setFill(Color.LIGHTBLUE);
                background.setStroke(Color.BLACK);

                cell.getChildren().add(background);
                cell.setPickOnBounds(true);

                int selectedRow = row;
                int selectedColumn = column;

                cell.setOnDragEntered(event -> {
                    System.out.println(
                            "DRAG ENTERED: " + selectedRow + ", " + selectedColumn
                    );
                });

                cell.setOnDragOver(event -> {
                    if (draggedShip != null &&
                            "naval-ship".equals(event.getDragboard().getString())) {

                        event.acceptTransferModes(TransferMode.MOVE);

                        System.out.println(
                                "DRAG OVER: " + selectedRow + ", " + selectedColumn
                        );

                        showShipPreview(selectedRow, selectedColumn);
                    }

                    event.consume();
                });

                cell.setOnDragDropped(event -> {
                    System.out.println("DRAG DROPPED");

                    boolean placed = false;

                    if (draggedShip != null &&
                            "naval-ship".equals(event.getDragboard().getString())) {

                        selectedShip = draggedShip;

                        placed = placeSelectedShip(
                                selectedRow,
                                selectedColumn
                        );
                    }

                    System.out.println("PLACED: " + placed);

                    event.setDropCompleted(placed);
                    event.consume();
                });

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



    private boolean placeSelectedShip(int row, int column) {
        removeShipPreview();
        if (selectedShip == null) {
            positionsArea.appendText("Select a ship first.\n");
            return false;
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

            return false;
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

        return true;
    }







    // ========== About game continuation ==========
    private void continueBattle(ActionEvent event) {
        if (!player.placeFleet()) {
            positionsArea.appendText("Place all ships first.\n");
            return;
        }

        positionGrid.setDisable(true);
        shipList.setDisable(true);
        continueBattleButton.setDisable(true);

        positionsArea.appendText("Fleet ready.\n");

        try {
            showGameView(event);
        } catch (IOException exception) {
            positionsArea.appendText("Could not load the game view.\n");
            exception.printStackTrace();
        }
    }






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
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }



    // idk
    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }

}
