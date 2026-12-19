package org.example.navalbattle.Models;

/**
 * Clase InvalidPlace.
 */
public class InvalidPlace extends RuntimeException {
    /**
     * Invalid place.
     * @param message valor de message
     */
    public InvalidPlace(String message) {
        super(message);
    }
}
