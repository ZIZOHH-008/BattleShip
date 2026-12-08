// ==================== CellState.java ====================
package org.example.navalbattle.Models;

public enum CellState {
    //Enums
    EMPTY,
    SHIP,
    WATER,
    HIT,
    SUNK;


    public boolean isShot() {
        return this == WATER || this == HIT || this == SUNK;
    }
}