package org.example.navalbattle.Models;

import java.io.Serializable;




/**
 * Class ShipComponent.
 */
public class ShipComponent implements Serializable {
    private static final long serialVersionUID = 1L;

    private int row;
    private int column;
    private boolean hit;
    private Ship ship;




    /**
     * Ship component.
     * @param ship the ship value
     * @param row the row value
     * @param column the column value
     */
    public ShipComponent(Ship ship, int row, int column) {
        this.ship = ship;
        this.row = row;
        this.column = column;
        this.hit = false;
    }




    // ========== About position ==========
    /**
     * Gets row.
     * @return resulting numeric value
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets column.
     * @return resulting numeric value
     */
    public int getColumn() {
        return column;
    }

    /**
     * Gets ship.
     * @return operation result
     */
    public Ship getShip() {
        return ship;
    }




    // ========== About state ==========
    /**
     * Marks the component as hit.
     */
    public void markAsHit() {
        hit = true;
    }

    /**
     * Checks whether hit.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isHit() {
        return hit;
    }
}