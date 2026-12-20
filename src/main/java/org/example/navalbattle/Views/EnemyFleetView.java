package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Ship;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Controllers.EnemyFleetController;

import java.io.IOException;


/**
 * Class EnemyFleetView.
 */
public class EnemyFleetView {
    private static final int CELL_SIZE = 46;
    private GridPane mainGrid;

    /**
     * Loads the view.
     * @param board the board value
     * @param backAction the backAction value
     * @return operation result
     * @throws IOException if an error occurs during the operation
     */
    public Parent load(Board board, Runnable backAction) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/org/example/navalbattle/EnemyFleetView.fxml"
                )
        );
        Parent root = loader.load();

        mainGrid = (GridPane) loader.getNamespace().get("mainGrid");

        EnemyFleetController controller = loader.getController();

        controller.setEnemyFleetView(this);
        controller.setBackAction(backAction);
        controller.setBoard(board);
        return root;
    }


    /**
     * Draw board.
     * @param board the board value
     */
    public void drawBoard(Board board) {
        mainGrid.getChildren().clear();

        mainGrid.setAlignment(Pos.CENTER);
        mainGrid.setHgap(1);
        mainGrid.setVgap(1);
        mainGrid.setGridLinesVisible(false);

        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {

                StackPane cell = new StackPane();

                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                cell.setMinSize(CELL_SIZE, CELL_SIZE);
                cell.setMaxSize(CELL_SIZE, CELL_SIZE);

                cell.setStyle(
                        "-fx-background-color: #dbeafe;" +
                                "-fx-border-color: #64748b;"
                );

                mainGrid.add(cell, column, row);
            }
        }

        for (Ship ship : board.getShips()) {
            drawShip(ship);
        }
    }



    /**
     * Draw ship.
     * @param ship the ship value
     */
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

        mainGrid.add(
                shipShape,
                ship.getStartColumn(),
                ship.getStartRow(),
                columnSpan,
                rowSpan
        );
    }
}
