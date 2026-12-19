package org.example.navalbattle.Models;

/**
 * Clase GameOver.
 */
public class GameOver extends RuntimeException {
    /**
     * Game over.
     * @param message valor de message
     */
    public GameOver(String message) {
        super(message);
    }
}
