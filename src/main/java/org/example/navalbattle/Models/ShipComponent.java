package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Clase ShipComponent.
 */
public class ShipComponent implements Serializable {
    private static final long serialUID = 1L;

    private int row;
    private int column;
    private boolean hit;
    private Ship ship;


    /**
     * Ship component.
     * @param ship valor de ship
     * @param row valor de row
     * @param column valor de column
     */
    public ShipComponent(Ship ship, int row, int column) {}



    // ========== About state ==========
    /**
     * Mark as hit.
     */
    public void markAsHit() {

    }
    /**
     * Indica si hit.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isHit() {
        return false;
    }



    // ========== About component info ==========
    /**
     * Retorna row.
     * @return valor resultante
     */
    public int getRow() {
        return 0;
    }


    /**
     * Retorna column.
     * @return valor resultante
     */
    public int getColumn() {
        return 0;
    }


    /**
     * Retorna ship.
     * @return valor resultante
     */
    public Ship getShip() {
        return null;
    }


    /**
     * Asigna position.
     * @param row valor de row
     * @param column valor de column
     */
    public void setPosition(int row, int column) {

    }
}