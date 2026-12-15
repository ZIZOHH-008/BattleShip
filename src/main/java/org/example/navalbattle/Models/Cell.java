package org.example.navalbattle.Models;

import java.io.Serializable;



public class Cell implements Serializable {
    private static final long serialUID = 1L;

    private int row;
    private int column;
    private CellState state;
    private ShipComponent shipComponent;


    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        this.state = CellState.EMPTY;
        this.shipComponent = null;
    }




    // ========== About shots ==========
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


    public boolean isShot() {
        return state.isShot();
    }




    // ========== About ship ==========
    public void attachShipComponent(ShipComponent shipComponent) {
        this.shipComponent = shipComponent;
        this.state = CellState.SHIP;
    }



    public void detachShipComponent() {
        this.shipComponent = null;
        this.state = CellState.EMPTY;
    }


    public boolean hasShip() {
        return shipComponent != null;
    }


    public ShipComponent getShipComponent() {
        return shipComponent;
    }




    // ========== About cell info ==========
    public int getRow() {
        return row;
    }


    public int getColumn() {
        return column;
    }


    public CellState getState() {
        return state;
    }


    public void setState(CellState state) {
        this.state = state;
    }
}