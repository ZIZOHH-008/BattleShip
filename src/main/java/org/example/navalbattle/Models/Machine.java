package org.example.navalbattle.Models;

import java.util.ArrayList;



public class Machine extends Player {
    private static final long serialUID = 1L;
    private ArrayList<Cell> availableTargets;


    public Machine() {
        super("Bot"); //Hereditary
    }



    // ========== About ships ==========
    public void placeShipsRandomly() {

    }



    // ========== About shots ==========
    public Cell chooseTarget(Board enemyBoard) {
        return null;
    }


    public void resetAvailableTargets(){

    }


    public void removeTarget(Cell cell) {

    }


}