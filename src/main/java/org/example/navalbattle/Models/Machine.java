package org.example.navalbattle.Models;

import java.util.ArrayList;



/**
 * Clase Machine.
 */
public class Machine extends Player {
    private static final long serialUID = 1L;
    private ArrayList<Cell> availableTargets;


    /**
     * Constructor de la clase.
     */
    public Machine() {
        super("Bot"); //Hereditary
    }



    // ========== About ships ==========
    /**
     * Place ships randomly.
     */
    public void placeShipsRandomly() {

    }



    // ========== About shots ==========
    /**
     * Choose target.
     * @param enemyBoard valor de enemyBoard
     * @return valor resultante
     */
    public Cell chooseTarget(Board enemyBoard) {
        return null;
    }


    /**
     * Reset available targets.
     */
    public void resetAvailableTargets(){

    }


    /**
     * Remove target.
     * @param cell valor de cell
     */
    public void removeTarget(Cell cell) {

    }


}