package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Clase Cell.
 */
public class Cell implements Serializable {
    private static final long serialUID = 1L;

    private int row;
    private int column;
    private CellState state;
    private ShipComponent shipComponent;


    /**
     * Constructor de la clase.
     * @param row valor de row
     * @param column valor de column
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
     * @return valor resultante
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
     * @param shipComponent valor de shipComponent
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
     * Has ship.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean hasShip() {
        return shipComponent != null;
    }




    // ========== About cell info ==========
    /**
     * Retorna row.
     * @return valor resultante
     */
    public int getRow() {
        return row;
    }


    /**
     * Retorna column.
     * @return valor resultante
     */
    public int getColumn() {
        return column;
    }


    /**
     * Retorna state.
     * @return valor resultante
     */
    public CellState getState() {
        return state;
    }


    /**
     * Asigna state.
     * @param state valor de state
     */
    public void setState(CellState state) {
        this.state = state;
    }


    /**
     * Retorna ship component.
     * @return valor resultante
     */
    public ShipComponent getShipComponent() {
        return shipComponent;
    }
}