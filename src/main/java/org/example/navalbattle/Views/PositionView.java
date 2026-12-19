package org.example.navalbattle.Views;

import javafx.event.EventHandler;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import org.example.navalbattle.Controllers.PositionController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Models.Ship;

import java.io.IOException;




/**
 * Clase PositionView.
 */
public class PositionView {
    private GridPane positionGrid;
    private Player player;
    private Board board;
    private Parent root;

    private static final int CELL_SIZE = BoardView.CELL_SIZE;
    private ShipShape previewShape;




    /**
     * Load.
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     */
    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/PositionView.fxml")
        );

        Parent root = loader.load();
        this.root = root;
        PositionController controller = loader.getController();

        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");

        setPlayer(player);

        controller.setPositionView(this);
        controller.setPlayer(player);

        return root;
    }



    /**
     * Obtiene root.
     * @return resultado de la operación
     */
    public Parent getRoot() {
        return root;
    }



    /**
     * Position view.
     * @param player parámetro player
     */
    public PositionView(Player player) {
        this.player = player;
    }



    /**
     * Establece player.
     * @param player parámetro player
     */
    public void setPlayer(Player player) {
        this.player = player;
        this.board = player.getPositionBoard();
    }





    // ========= Draw ==========
    /**
     * Draw board.
     */
    public void drawBoard() {
        BoardView.createBoard(positionGrid);
    }




    /**
     * Draw ship.
     * @param ship parámetro ship
     */
    public void drawShip(Ship ship) {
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






    // ========= idk ==========
    /**
     * Update dragged ship position.
     * @param draggedShipShape parámetro draggedShipShape
     * @param dragLayer parámetro dragLayer
     * @param sceneX parámetro sceneX
     * @param sceneY parámetro sceneY
     */
    public void updateDraggedShipPosition(
            ShipShape draggedShipShape,
            Pane dragLayer,
            double sceneX,
            double sceneY
    ) {
        Point2D position = dragLayer.sceneToLocal(sceneX, sceneY);

        draggedShipShape.setLayoutX(position.getX() - CELL_SIZE / 2);
        draggedShipShape.setLayoutY(position.getY() - CELL_SIZE / 2);
    }




    /**
     * Show ship type.
     * @param pane parámetro pane
     * @param availableShip parámetro availableShip
     * @param dragHandler parámetro dragHandler
     */
    public void showShipType(
            StackPane pane,
            Ship availableShip,
            EventHandler<MouseEvent> dragHandler
    ) {
        pane.getChildren().clear();

        if (availableShip == null) {
            pane.setDisable(true);
            pane.setOnMousePressed(null);
            return;
        }

        pane.setDisable(false);

        ShipShape shipShape = new ShipShape(availableShip, 30);
        shipShape.setMouseTransparent(true);

        pane.getChildren().add(shipShape);
        pane.setOnMousePressed(dragHandler);
    }





    /**
     * Show ship preview.
     * @param ship parámetro ship
     * @param row parámetro row
     * @param column parámetro column
     */
    public void showShipPreview(Ship ship, int row, int column) {
        previewShape = new ShipShape(ship, CELL_SIZE);

        previewShape.setOpacity(0.5);
        previewShape.setMouseTransparent(true);

        positionGrid.add(previewShape, column, row);

        if (ship.getOrientation() == Orientation.HORIZONTAL) {
            GridPane.setColumnSpan(previewShape, ship.getSize());
        } else {
            GridPane.setRowSpan(previewShape, ship.getSize());
        }
    }




    /**
     * Remove ship preview.
     */
    public void removeShipPreview() {
        if (previewShape != null) {
            positionGrid.getChildren().remove(previewShape);
            previewShape = null;
        }
    }
}