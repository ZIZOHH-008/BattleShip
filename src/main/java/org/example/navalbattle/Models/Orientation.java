package org.example.navalbattle.Models;



/**
 * Enum Orientation.
 */
public enum Orientation {
    // enum variables
    HORIZONTAL,
    VERTICAL;



    /**
     * Returns the opposite orientation.
     * @return operation result
     */
    public Orientation opposite() {
        if (this == HORIZONTAL) {
            return VERTICAL;
        }
        return HORIZONTAL;
    }


    /**
     * Gets row step.
     * @return resulting numeric value
     */
    public int getRowStep() {
        if (this == VERTICAL) {
            return 1;
        }
        return 0;
    }


    /**
     * Gets column step.
     * @return resulting numeric value
     */
    public int getColumnStep() {
        if (this == HORIZONTAL) {
            return 1;
        }
        return 0;
    }
}