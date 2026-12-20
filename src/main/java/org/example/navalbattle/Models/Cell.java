package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Class Cell.
 */
public class Cell implements Serializable {
    private static final long serialVersionUID = 1L;

    private int row;
    private int column;
    private CellState state;
    private ShipComponent shipComponent;


    /**
     * Creates a new instance.
     * @param row the row value
     * @param column the column value
     */
    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        this.state = CellState.EMPTY;
        this.shipComponent = null;
    }





    // ========== About shots ==========
    /**
     * Processes an incoming shot.
     * @return operation result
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
     * Checks whether shot.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isShot() {
        return state.isShot();
    }





    // ========== About ship ==========
    /**
     * Attaches a ship component.
     * @param shipComponent the shipComponent value
     */
    public void attachShipComponent(ShipComponent shipComponent) {
        this.shipComponent = shipComponent;
        this.state = CellState.SHIP;
    }



    /**
     * Detaches a ship component.
     */
    public void detachShipComponent() {
        this.shipComponent = null;
        this.state = CellState.EMPTY;
    }


    /**
     * Checks whether it has ship.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean hasShip() {
        return shipComponent != null;
    }


    /**
     * Gets ship component.
     * @return operation result
     */
    public ShipComponent getShipComponent() {
        return shipComponent;
    }





    // ========== About cell info ==========
    /**
     * Gets row.
     * @return resulting numeric value
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets state.
     * @return operation result
     */
    public CellState getState() {
        return state;
    }


    /**
     * Gets column.
     * @return resulting numeric value
     */
    public int getColumn() {
        return column;
    }
}