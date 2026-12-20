package org.example.navalbattle.Models;

/**
 * Class GameOver.
 */
public class GameOver extends RuntimeException {
    /**
     * Game over.
     * @param message the message value
     */
    public GameOver(String message) {
        super(message);
    }
}
