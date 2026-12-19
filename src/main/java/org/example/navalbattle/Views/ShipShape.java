
package org.example.navalbattle.Views;

import org.example.navalbattle.Models.Orientation;
import org.example.navalbattle.Models.Ship;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeType;




/**
 * Clase ShipShape.
 */
public class ShipShape extends Group {

    private Ship ship;
    private double cellSize;

    private static final Color SHIP_COLOR = Color.DARKSLATEGRAY;
    private static final Color BORDER_COLOR = Color.BLACK;



    /**
     * Ship shape.
     * @param ship parámetro ship
     * @param cellSize parámetro cellSize
     */
    public ShipShape(Ship ship, double cellSize) {
        this.ship = ship;
        this.cellSize = cellSize;

        drawShip();
    }



    /**
     * Draw ship.
     */
    private void drawShip() {
        int shipSize = ship.getSize();

        boolean horizontal = ship.getOrientation() == Orientation.HORIZONTAL;

        double width;
        double height;

        if (horizontal) {
            width = shipSize * cellSize;
            height = cellSize;
        } else {
            width = cellSize;
            height = shipSize * cellSize;
        }

        Rectangle body = new Rectangle(width, height);
        body.setFill(SHIP_COLOR);
        body.setStroke(BORDER_COLOR);
        body.setStrokeType(StrokeType.INSIDE);
        body.setStrokeWidth(2);
        body.setArcWidth(25);
        body.setArcHeight(25);

        getChildren().add(body);

        drawDivisions(shipSize, horizontal);
    }



    /**
     * Draw divisions.
     * @param shipSize parámetro shipSize
     * @param horizontal parámetro horizontal
     */
    private void drawDivisions(int shipSize, boolean horizontal) {
        for (int i = 1; i < shipSize; i++) {
            Line division;

            if (horizontal) {
                double x = i * cellSize;

                division = new Line(
                        x, 1,
                        x, cellSize - 1
                );
            } else {
                double y = i * cellSize;

                division = new Line(
                        1, y,
                        cellSize - 1, y
                );
            }

            division.setStroke(BORDER_COLOR);
            division.setStrokeWidth(1.5);
            division.setStrokeLineCap(StrokeLineCap.BUTT);

            getChildren().add(division);
        }
    }
}
