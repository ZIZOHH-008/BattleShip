package org.example.navalbattle.Views;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import org.example.navalbattle.Models.ShotResult;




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




    public static void showShotResult(StackPane cell, ShotResult result, boolean isMainBoard) {
        if (cell == null) {
            return;
        }

        Label marker = null;

        for (Node node : cell.getChildren()) {
            if (node instanceof Label) {
                marker = (Label) node;
                break;
            }
        }

        if (marker == null) {
            marker = new Label();
            marker.setMouseTransparent(true);
            cell.getChildren().add(marker);
        }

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

        marker.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #000000;"
        );
    }
}