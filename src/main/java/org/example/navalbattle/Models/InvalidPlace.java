package org.example.navalbattle.Models;

/**
 * Clase InvalidPlace.
 */
public class InvalidPlace extends RuntimeException {
    /**
     * Invalid place.
     * @param message parámetro message
     */
    public InvalidPlace(String message) {
        super(message);
    }
}
