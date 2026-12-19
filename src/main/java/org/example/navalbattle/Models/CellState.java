// ==================== CellState.java ====================
package org.example.navalbattle.Models;

/**
 * Enumeración CellState.
 */
public enum CellState {
    //Enums
    EMPTY,
    SHIP,
    WATER,
    HIT,
    SUNK;


    /**
     * Indica si shot.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isShot() {
        return this == WATER || this == HIT || this == SUNK;
    }
}