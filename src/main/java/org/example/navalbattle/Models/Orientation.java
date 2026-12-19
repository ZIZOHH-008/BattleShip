package org.example.navalbattle.Models;



/**
 * Enumeración Orientation.
 */
public enum Orientation {
    // enum variables
    HORIZONTAL,
    VERTICAL;



    /**
     * Opposite.
     * @return valor resultante
     */
    public Orientation opposite() {
        if (this == HORIZONTAL) {
            return VERTICAL;
        }
        return HORIZONTAL;
    }


    /**
     * Retorna row step.
     * @return valor resultante
     */
    public int getRowStep() {
        if (this == VERTICAL) {
            return 1;
        }
        return 0;
    }


    /**
     * Retorna column step.
     * @return valor resultante
     */
    public int getColumnStep() {
        if (this == HORIZONTAL) {
            return 1;
        }
        return 0;
    }
}