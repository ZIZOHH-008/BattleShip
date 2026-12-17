package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Ship;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Controllers.EnemyFleetController;

import java.io.IOException;


public class EnemyFleetView {
    private static final int CELL_SIZE = 46;
    private GridPane mainGrid;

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


    public void drawBoard(Board board) {
        mainGrid.setAlignment(Pos.CENTER);
        mainGrid.setGridLinesVisible(false);
        mainGrid.getChildren().clear();

        for (int row = 0; row < board.getSize(); row++) {

            for (int column = 0; column < board.getSize(); column++) {

                StackPane cell = new StackPane();

                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                cell.setMinSize(CELL_SIZE, CELL_SIZE);
                cell.setMaxSize(CELL_SIZE, CELL_SIZE);

                Rectangle background = new Rectangle(
                        CELL_SIZE,
                        CELL_SIZE
                );

                background.setMouseTransparent(true);
                background.setFill(Color.LIGHTBLUE);
                background.setStroke(Color.BLACK);

                cell.getChildren().add(background);

                mainGrid.add(cell, column, row);
            }
        }

        for (Ship ship : board.getShips()) {
            drawShip(ship);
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

        mainGrid.add(
                shipShape,
                ship.getStartColumn(),
                ship.getStartRow(),
                columnSpan,
                rowSpan
        );
    }
}
