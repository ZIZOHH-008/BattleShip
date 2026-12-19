package org.example.navalbattle.Models;

/**
 * Clase InvalidShot.
 */
public class InvalidShot extends RuntimeException {
    /**
     * Invalid shot.
     * @param message valor de message
     */
    public InvalidShot(String message) {
        super(message);
    }
}
