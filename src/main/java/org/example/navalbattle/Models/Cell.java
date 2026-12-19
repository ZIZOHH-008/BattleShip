package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Clase Cell.
 */
public class Cell implements Serializable {
    private static final long serialVersionUID = 1L;

    private int row;
    private int column;
    private CellState state;
    private ShipComponent shipComponent;


    /**
     * Constructor de la clase.
     * @param row parámetro row
     * @param column parámetro column
     */
    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        this.state = CellState.EMPTY;
        this.shipComponent = null;
    }





    // ========== About shots ==========
    /**
     * Receive shot.
     * @return resultado de la operación
     */
    public ShotResult receiveShot() {
        if (shipComponent == null) {
            state = CellState.WATER;
            return ShotResult.WATER;
        }

        shipComponent.markAsHit();
        Ship ship = shipComponent.getShip();

        if (ship.isSunk()) {
            state = CellState.SUNK;
            return ShotResult.SUNK;
        }

        state = CellState.HIT;
        return ShotResult.HIT;
    }


    /**
     * Indica si shot.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isShot() {
        return state.isShot();
    }





    // ========== About ship ==========
    /**
     * Attach ship component.
     * @param shipComponent parámetro shipComponent
     */
    public void attachShipComponent(ShipComponent shipComponent) {
        this.shipComponent = shipComponent;
        this.state = CellState.SHIP;
    }



    /**
     * Detach ship component.
     */
    public void detachShipComponent() {
        this.shipComponent = null;
        this.state = CellState.EMPTY;
    }


    /**
     * Indica si tiene ship.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean hasShip() {
        return shipComponent != null;
    }


    /**
     * Obtiene ship component.
     * @return resultado de la operación
     */
    public ShipComponent getShipComponent() {
        return shipComponent;
    }





    // ========== About cell info ==========
    /**
     * Obtiene row.
     * @return valor numérico resultante
     */
    public int getRow() {
        return row;
    }

    /**
     * Obtiene state.
     * @return resultado de la operación
     */
    public CellState getState() {
        return state;
    }


    /**
     * Obtiene column.
     * @return valor numérico resultante
     */
    public int getColumn() {
        return column;
    }
}