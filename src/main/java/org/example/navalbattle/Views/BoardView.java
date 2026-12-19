package org.example.navalbattle.Views;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import org.example.navalbattle.Models.ShotResult;





/**
 * Clase BoardView.
 */
public class BoardView {
    public static final int CELL_SIZE = 46;

    /**
     * Create board.
     * @param grid parámetro grid
     */
    public static void createBoard(GridPane grid) {
        int boardSize = 10;

        grid.getChildren().clear();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(1);
        grid.setVgap(1);
        grid.setGridLinesVisible(false);

        for (int row = 0; row < boardSize; row++) {
            for (int column = 0; column < boardSize; column++) {

                StackPane cell = new StackPane();

                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                cell.setMinSize(CELL_SIZE, CELL_SIZE);
                cell.setMaxSize(CELL_SIZE, CELL_SIZE);

                cell.setStyle(
                        "-fx-background-color: #dbeafe;" +
                                "-fx-border-color: #64748b;"
                );

                grid.add(cell, column, row);
            }
        }
    }

    /**
     * Show shot result.
     * @param cell parámetro cell
     * @param result parámetro result
     * @param isMainBoard parámetro isMainBoard
     */
    public static void showShotResult(
            StackPane cell,
            ShotResult result,
            boolean isMainBoard) {

        if (cell == null) {
            return;
        }

        cell.getChildren().clear();

        if (result == ShotResult.WATER) {
            Label marker = new Label("X");

            marker.setStyle(
                    "-fx-font-size: 16px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #000000;"
            );

            cell.getChildren().add(marker);
            cell.setStyle("-fx-background-color: #93c5fd;");

        } else if (result == ShotResult.HIT) {
            cell.getChildren().add(createBomb());
            cell.setStyle("-fx-background-color: #fde68a;");

        } else if (result == ShotResult.SUNK) {
            cell.getChildren().add(createFire());
            cell.setStyle("-fx-background-color: #fed7aa;");
        }
    }

    /**
     * Create bomb.
     * @return resultado de la operación
     */
    private static Group createBomb() {
        Circle body = new Circle(9, Color.BLACK);

        Rectangle fuse = new Rectangle(4, 8);
        fuse.setFill(Color.DARKGRAY);
        fuse.setRotate(45);
        fuse.setTranslateX(8);
        fuse.setTranslateY(-8);

        Circle spark = new Circle(2, Color.ORANGE);
        spark.setTranslateX(12);
        spark.setTranslateY(-12);

        Group bomb = new Group(body, fuse, spark);

        bomb.setMouseTransparent(true);

        return bomb;
    }

    /**
     * Create fire.
     * @return resultado de la operación
     */
    private static Group createFire() {
        Polygon outerFlame = new Polygon(
                0.0, 18.0,
                -13.0, 4.0,
                -9.0, -8.0,
                -3.0, -2.0,
                2.0, -18.0,
                9.0, -5.0,
                13.0, 7.0
        );

        outerFlame.setFill(Color.ORANGERED);

        Polygon innerFlame = new Polygon(
                0.0, 12.0,
                -6.0, 3.0,
                -2.0, -5.0,
                2.0, 0.0,
                5.0, 5.0
        );

        innerFlame.setFill(Color.YELLOW);

        Group fire = new Group(outerFlame, innerFlame);

        fire.setMouseTransparent(true);

        return fire;
    }
}
