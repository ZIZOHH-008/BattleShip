package org.example.navalbattle.Models;

import java.io.Serializable;




public class ShipComponent implements Serializable {
    private static final long serialVersionUID = 1L;

    private int row;
    private int column;
    private boolean hit;
    private Ship ship;




    public ShipComponent(Ship ship, int row, int column) {
        this.ship = ship;
        this.row = row;
        this.column = column;
        this.hit = false;
    }




    // ========== About position ==========
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Ship getShip() {
        return ship;
    }




    // ========== About state ==========
    public void markAsHit() {
        hit = true;
    }

    public boolean isHit() {
        return hit;
    }



    public void setPosition(int row, int column) {
    }
}