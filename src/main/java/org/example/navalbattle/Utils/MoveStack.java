package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Cell;
import java.io.Serializable;
import java.util.Stack;




public class MoveStack implements Serializable {
    private static final long serialUID = 1L;

    private Stack<Cell> moves;



    public MoveStack() {}



    // ========== About operations ==========
    public void push(Cell cell) {

    }


    public Cell pop() {
        return null;
    }


    public Cell peek() { return null;
    }


    public void clear() {

    }



    // ========== About stack info ==========
    public boolean isEmpty() {
        return false;
    }


    public int size() {
        return 0;
    }


}