package org.example.navalbattle.Models;

import java.io.Serializable;




/**
 * Clase ShipComponent.
 */
public class ShipComponent implements Serializable {
    private static final long serialVersionUID = 1L;

    private int row;
    private int column;
    private boolean hit;
    private Ship ship;




    /**
     * Ship component.
     * @param ship parámetro ship
     * @param row parámetro row
     * @param column parámetro column
     */
    public ShipComponent(Ship ship, int row, int column) {
        this.ship = ship;
        this.row = row;
        this.column = column;
        this.hit = false;
    }




    // ========== About position ==========
    /**
     * Obtiene row.
     * @return valor numérico resultante
     */
    public int getRow() {
        return row;
    }

    /**
     * Obtiene column.
     * @return valor numérico resultante
     */
    public int getColumn() {
        return column;
    }

    /**
     * Obtiene ship.
     * @return resultado de la operación
     */
    public Ship getShip() {
        return ship;
    }




    // ========== About state ==========
    /**
     * Mark as hit.
     */
    public void markAsHit() {
        hit = true;
    }

    /**
     * Indica si hit.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isHit() {
        return hit;
    }
}