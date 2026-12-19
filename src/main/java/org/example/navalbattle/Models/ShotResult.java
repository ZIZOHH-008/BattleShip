package org.example.navalbattle.Models;



/**
 * Enumeración ShotResult.
 */
public enum ShotResult {
    //Enums
    WATER,
    HIT,
    SUNK;


    /**
     * Allows another shot.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean allowsAnotherShot() {
        if (this == WATER) {
            return false;
        }
        return true;
    }
}