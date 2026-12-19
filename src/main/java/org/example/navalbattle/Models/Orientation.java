package org.example.navalbattle.Models;



public enum Orientation {
    // enum variables
    HORIZONTAL,
    VERTICAL;



    public Orientation opposite() {
        if (this == HORIZONTAL) {
            return VERTICAL;
        }
        return HORIZONTAL;
    }


    public int getRowStep() {
        if (this == VERTICAL) {
            return 1;
        }
        return 0;
    }


    public int getColumnStep() {
        if (this == HORIZONTAL) {
            return 1;
        }
        return 0;
    }
}