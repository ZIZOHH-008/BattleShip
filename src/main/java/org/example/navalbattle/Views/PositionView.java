package org.example.navalbattle.Views;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.example.navalbattle.Controllers.PositionController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Models.Ship;

import java.io.IOException;




public class PositionView {
    private GridPane positionGrid;
    private Player player;
    private Board board;

    private static final int CELL_SIZE = 43;



    public PositionView(Player player) {
        this.player = player;
    }



    public void setPlayer(Player player) {
        this.player = player;
        this.board = player.getPositionBoard();
    }







    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/PositionView.fxml")
        );

        Parent root = loader.load();
        PositionController controller = loader.getController();

        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");

        setPlayer(player);

        controller.setPositionView(this);
        controller.setPlayer(player);

        BoardView.createBoard(positionGrid);

        return root;
    }





    public void drawBoard() {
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

                positionGrid.add(cell, column, row);
            }
        }
    }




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




    public void removeShipPreview(ShipShape previewShape) {
        if (previewShape != null) {
            positionGrid.getChildren().remove(previewShape);
        }
    }
}