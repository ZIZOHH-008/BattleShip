package org.example.navalbattle.Models;

/**
 * Class InvalidShot.
 */
public class InvalidShot extends RuntimeException {
    /**
     * Invalid shot.
     * @param message the message value
     */
    public InvalidShot(String message) {
        super(message);
    }
}
