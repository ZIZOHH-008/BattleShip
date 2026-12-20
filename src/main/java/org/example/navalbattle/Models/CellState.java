package org.example.navalbattle.Models;

/**
 * Enum CellState.
 */
public enum CellState {
    //Enums
    EMPTY,
    SHIP,
    WATER,
    HIT,
    SUNK;


    /**
     * Checks whether shot.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isShot() {
        return this == WATER || this == HIT || this == SUNK;
    }
}