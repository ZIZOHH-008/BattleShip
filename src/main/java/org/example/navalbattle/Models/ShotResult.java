package org.example.navalbattle.Models;



public enum ShotResult {
    //Enums
    WATER,
    HIT,
    SUNK;


    public boolean allowsAnotherShot() {
        if (this == WATER) {
            return false;
        }
        return true;
    }
}