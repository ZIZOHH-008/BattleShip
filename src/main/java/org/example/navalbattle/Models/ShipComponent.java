package org.example.navalbattle.Models;

import java.io.Serializable;



public class ShipComponent implements Serializable {
    private static final long serialUID = 1L;

    private int row;
    private int column;
    private boolean hit;
    private Ship ship;


    public ShipComponent(Ship ship, int row, int column) {}



    // ========== About state ==========
    public void markAsHit() {

    }
    public boolean isHit() {
        return false;
    }



    // ========== About component info ==========
    public int getRow() {
        return 0;
    }


    public int getColumn() {
        return 0;
    }


    public Ship getShip() {
        return null;
    }


    public void setPosition(int row, int column) {

    }
}