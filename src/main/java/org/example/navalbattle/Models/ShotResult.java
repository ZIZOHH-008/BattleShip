package org.example.navalbattle.Models;



/**
 * Enum ShotResult.
 */
public enum ShotResult {
    //Enums
    WATER,
    HIT,
    SUNK;


    /**
     * Indicates whether another shot is allowed.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean allowsAnotherShot() {
        if (this == WATER) {
            return false;
        }
        return true;
    }
}