package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Cell;
import java.io.Serializable;
import java.util.Stack;




/**
 * Clase MoveStack.
 */
public class MoveStack implements Serializable {
    private static final long serialUID = 1L;

    private Stack<Cell> moves;



    /**
     * Move stack.
     */
    public MoveStack() {}



    // ========== About operations ==========
    /**
     * Push.
     * @param cell valor de cell
     */
    public void push(Cell cell) {

    }


    /**
     * Pop.
     * @return valor resultante
     */
    public Cell pop() {
        return null;
    }


    public Cell peek() { return null;
    }


    /**
     * Clear.
     */
    public void clear() {

    }



    // ========== About stack info ==========
    /**
     * Indica si empty.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isEmpty() {
        return false;
    }


    /**
     * Size.
     * @return valor resultante
     */
    public int size() {
        return 0;
    }


}