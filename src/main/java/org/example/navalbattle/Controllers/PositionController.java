package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.*;
import javafx.scene.layout.Pane;
import org.example.navalbattle.Models.*;
import org.example.navalbattle.Views.BoardView;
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

import java.io.IOException;
import java.util.ArrayList;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import javafx.scene.Node;
import javafx.scene.Parent;

import org.example.navalbattle.Views.EnemyFleetView;




/**
 * Class PositionController.
 */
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

    @FXML private Button EnemyFleetButton;
    private Machine machine;

    private static final int CELL_SIZE = BoardView.CELL_SIZE;

    private IAlertBox alertBox = new AlertBox();

    private Player player;
    private Board board;
    private Ship selectedShip;
    private ArrayList<Ship> fleet;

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
    /**
     * Initializes the controller.
     */
    public void initialize() {
        continueBattleButton.setDisable(true);
        positionGrid.setFocusTraversable(true);
        positionGrid.setOnKeyPressed(event -> handleKeyPressed(event));
        continueBattleButton.setOnAction(event -> continueBattle(event));
        EnemyFleetButton.setOnAction(this::showEnemyFleet);
    }


    /**
     * Sets player.
     * @param player the player value
     */
    public void setPlayer(Player player) {
        this.player = player;
        this.board = player.getPositionBoard();

        createFleet();

        machine = new Machine();
        machine.placeRandomFleet();

        positionView.drawBoard();

        showAvailableShips();
        updateShipAmounts();

        positionGrid.requestFocus();
    }






    // =========== Drag ==============0
    /**
     * Start ship drag.
     * @param ship the ship value
     * @param event the event value
     */
    private void startShipDrag(Ship ship, MouseEvent event) {
        if (ship == null || ship.isPlaced()) {
            return;
        }

        if (draggedShip != null) {
            cleanupShipDrag();
        }

        selectedShip = ship;
        draggedShip = ship;

        dragScene = positionGrid.getScene();
        dragLayer = (Pane) dragScene.getRoot();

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

        rotateHandler = keyEvent -> {
            if (keyEvent.getCode() == KeyCode.R && draggedShip != null) {
                draggedShip.rotate();

                dragLayer.getChildren().remove(draggedShipShape);

                draggedShipShape = new ShipShape(draggedShip, CELL_SIZE);
                draggedShipShape.setMouseTransparent(true);

                dragLayer.getChildren().add(draggedShipShape);

                positionView.updateDraggedShipPosition(
                        draggedShipShape,
                        dragLayer,
                        lastSceneX,
                        lastSceneY
                );

                keyEvent.consume();
            }
        };

        dragScene.addEventHandler(
                MouseEvent.MOUSE_DRAGGED,
                dragHandler
        );

        dragScene.addEventHandler(
                MouseEvent.MOUSE_RELEASED,
                releaseHandler
        );

        dragScene.addEventFilter(
                KeyEvent.KEY_PRESSED,
                rotateHandler
        );

        updateDraggedShip(event);

        event.consume();
    }


    /**
     * Update dragged ship.
     * @param event the event value
     */
    private void updateDraggedShip(MouseEvent event) {
        lastSceneX = event.getSceneX();
        lastSceneY = event.getSceneY();

        positionView.updateDraggedShipPosition(
                draggedShipShape,
                dragLayer,
                lastSceneX,
                lastSceneY
        );

        Point2D position = positionGrid.sceneToLocal(
                lastSceneX,
                lastSceneY
        );

        double cellWidth = positionGrid.getWidth() / board.getSize();
        double cellHeight = positionGrid.getHeight() / board.getSize();

        boolean insideBoard =
                position.getX() >= 0 &&
                        position.getY() >= 0 &&
                        position.getX() < positionGrid.getWidth() &&
                        position.getY() < positionGrid.getHeight();

        if (insideBoard) {
            int row = (int) (position.getY() / cellHeight);
            int column = (int) (position.getX() / cellWidth);

            showShipPreview(row, column);
        } else {
            clearShipPreview();
        }
    }


    /**
     * Cleanup ship drag.
     */
    private void cleanupShipDrag() {
        if (dragScene != null) {
            if (dragHandler != null) {
                dragScene.removeEventHandler(
                        MouseEvent.MOUSE_DRAGGED,
                        dragHandler
                );
            }

            if (releaseHandler != null) {
                dragScene.removeEventHandler(
                        MouseEvent.MOUSE_RELEASED,
                        releaseHandler
                );
            }

            if (rotateHandler != null) {
                dragScene.removeEventFilter(
                        KeyEvent.KEY_PRESSED,
                        rotateHandler
                );
            }
        }

        if (dragLayer != null && draggedShipShape != null) {
            dragLayer.getChildren().remove(draggedShipShape);
        }

        dragHandler = null;
        releaseHandler = null;
        rotateHandler = null;

        draggedShipShape = null;
        draggedShip = null;
        selectedShip = null;

        dragScene = null;
        dragLayer = null;
    }


    /**
     * Finish ship drag.
     * @param event the event value
     */
    private void finishShipDrag(MouseEvent event) {
        try {
            Point2D position = positionGrid.sceneToLocal(
                    event.getSceneX(),
                    event.getSceneY()
            );

            double cellWidth = positionGrid.getWidth() / board.getSize();
            double cellHeight = positionGrid.getHeight() / board.getSize();

            boolean insideBoard =
                    position.getX() >= 0 &&
                            position.getY() >= 0 &&
                            position.getX() < positionGrid.getWidth() &&
                            position.getY() < positionGrid.getHeight();

            if (insideBoard && selectedShip != null) {
                int row = (int) (position.getY() / cellHeight);
                int column = (int) (position.getX() / cellWidth);

                placeSelectedShip(row, column);
            }

        } finally {
            cleanupShipDrag();
        }
    }





    // ========== About orientation ==========
    /**
     * Handle key pressed.
     * @param event the event value
     */
    private void handleKeyPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.R) {
            rotateSelectedShip();
            event.consume();
        }
    }

    /**
     * Rotate selected ship.
     */
    private void rotateSelectedShip() {
        if (selectedShip == null || selectedShip.isPlaced()) {
            return;
        }

        int row = previewRow;
        int column = previewColumn;

        clearShipPreview();
        selectedShip.rotate();

        if (row >= 0 && column >= 0) {
            showShipPreview(row, column);
        }
    }





    // ========== About fleet ==========
    /**
     * Create fleet.
     */
    private void createFleet() {
        ShipFactory shipFactory = new ShipFactory();
        fleet = shipFactory.createFleet();
    }


    /**
     * Show available ships.
     */
    private void showAvailableShips() {
        showShipType(aircraftCarrierPane, "aircraft");
        showShipType(submarinePane, "submarine");
        showShipType(destroyerPane, "destroyer");
        showShipType(frigatePane, "frigate");
    }



    /**
     * Show ship type.
     * @param pane the pane value
     * @param shipName the shipName value
     */
    private void showShipType(StackPane pane, String shipName) {
        Ship availableShip = null;

        for (int i = 0; i < fleet.size(); i++) {
            Ship ship = fleet.get(i);

            if (ship.getName().toLowerCase().contains(shipName)) {
                availableShip = ship;
                break;
            }
        }

        Ship selectedAvailableShip = availableShip;

        positionView.showShipType(
                pane,
                selectedAvailableShip,
                event -> {
                    if (selectedAvailableShip != null) {
                        startShipDrag(selectedAvailableShip, event);
                    }
                    event.consume();
                }
        );
    }



    /**
     * Update ship amounts.
     */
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





    // ========== About board ==========
    /**
     * Show ship preview.
     * @param row the row value
     * @param column the column value
     */
    private void showShipPreview(int row, int column) {
        clearShipPreview();

        if (selectedShip == null || selectedShip.isPlaced()) {
            return;
        }

        previewRow = row;
        previewColumn = column;

        selectedShip.place(
                row,
                column,
                selectedShip.getOrientation()
        );

        boolean valid = board.canPlaceShip(selectedShip);

        selectedShip.unplace();

        if (!valid) {
            return;
        }

        positionView.showShipPreview(selectedShip, row, column);
    }



    /**
     * Clear ship preview.
     */
    private void clearShipPreview() {
        positionView.removeShipPreview();

        previewRow = -1;
        previewColumn = -1;
    }



    /**
     * Place selected ship.
     * @param row the row value
     * @param column the column value
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    private boolean placeSelectedShip(int row, int column) {
        clearShipPreview();
        if (selectedShip == null) {
            positionsArea.setText("Select a ship first.");
            return false;
        }

        selectedShip.place(
                row,
                column,
                selectedShip.getOrientation()
        );

        try {
            board.validatePlacement(selectedShip);
            board.placeShip(selectedShip);
        } catch (InvalidPlace exception) {
            selectedShip.unplace();
            positionsArea.setText(exception.getMessage());
            return false;
        }

        positionView.drawShip(selectedShip);

        fleet.remove(selectedShip);
        selectedShip = null;

        showAvailableShips();
        updateShipAmounts();

        positionsArea.setText("Ship placed successfully.");

        if (player.placeFleet()) {
            positionsArea.setText("Fleet completed. Press continue.");
            continueBattleButton.setDisable(false);
        }

        return true;
    }







    // ========== About game continuation ==========
    /**
     * Continue battle.
     * @param event the event value
     */
    private void continueBattle(ActionEvent event) {
        if (!player.placeFleet()) {
            positionsArea.setText("Place all ships first.");
            return;
        }

        positionGrid.setDisable(true);
        shipList.setDisable(true);
        continueBattleButton.setDisable(true);

        try {
            showGameView(event);
        } catch (IOException exception) {
            positionsArea.setText("Could not load the game view.");
            exception.printStackTrace();
        }
    }






    // =========== Show View ==========
    @FXML
    /**
     * Sets position view.
     * @param positionView the positionView value
     */
    public void setPositionView(PositionView positionView) {
        this.positionView = positionView;
    }



    /**
     * Shows the game view.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    public void showGameView(ActionEvent event) throws IOException {
        machine.setShootStrategy(new AdjacentShot());

        Game game = new Game(player, machine);

        NavigatorController navigator = new NavigatorController();
        navigator.showGameView(event, game);
    }



    @FXML
    /**
     * Exits the game.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }



    // idk
    @FXML
    /**
     * Shows instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }



    /**
     * Shows the enemy fleet.
     * @param event the event value
     */
    private void showEnemyFleet(ActionEvent event) {
        try {
            Scene scene = ((Node) event.getSource()).getScene();
            EnemyFleetView enemyFleetView = new EnemyFleetView();
            Parent enemyRoot = enemyFleetView.load(
                    machine.getPositionBoard(),
                    () -> scene.setRoot(positionView.getRoot())
            );
            scene.setRoot(enemyRoot);

        } catch (IOException exception) {
        exception.printStackTrace();
        positionsArea.setText("Could not load enemy fleet view.");
        }
    }

}