package org.example.navalbattle.Models;

/**
 * Class InvalidPlace.
 */
public class InvalidPlace extends RuntimeException {
    /**
     * Invalid place.
     * @param message the message value
     */
    public InvalidPlace(String message) {
        super(message);
    }
}
