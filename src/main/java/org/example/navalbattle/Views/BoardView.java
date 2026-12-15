package org.example.navalbattle.Views;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;




public class BoardView {

    public static void createBoard(GridPane grid) {
        int boardSize = 10;
        double cellSize = 46;

        grid.setAlignment(Pos.CENTER);
        grid.setHgap(1);
        grid.setVgap(1);
        grid.setGridLinesVisible(false);

        for (int row = 0; row < boardSize; row++) {
            for (int column = 0; column < boardSize; column++) {

                StackPane cell = new StackPane();

                cell.setPrefSize(cellSize, cellSize);
                cell.setMinSize(cellSize, cellSize);
                cell.setMaxSize(cellSize, cellSize);

                cell.setStyle(
                        "-fx-background-color: #dbeafe;" +
                                "-fx-border-color: #64748b;"
                );

                grid.add(cell, column, row);
            }
        }
    }
}