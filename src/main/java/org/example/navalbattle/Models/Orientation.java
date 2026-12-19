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
     * @return resultado de la operación
     */
    public Orientation opposite() {
        if (this == HORIZONTAL) {
            return VERTICAL;
        }
        return HORIZONTAL;
    }


    /**
     * Obtiene row step.
     * @return valor numérico resultante
     */
    public int getRowStep() {
        if (this == VERTICAL) {
            return 1;
        }
        return 0;
    }


    /**
     * Obtiene column step.
     * @return valor numérico resultante
     */
    public int getColumnStep() {
        if (this == HORIZONTAL) {
            return 1;
        }
        return 0;
    }
}