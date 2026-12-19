package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Clase Player.
 */
public class Player implements Serializable {
    private static final long serialID = 1L;

    private String nickname;
    private Board positionBoard;
    private int sunkShipsCount;



    /**
     * Constructor de la clase.
     * @param nickname valor de nickname
     */
    public Player(String nickname) {}




    // ========== About fleet ==========
    /**
     * Place fleet.
     * @param board valor de board
     */
    public void placeFleet(Board board) {

    }


    /**
     * Has lost.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean hasLost() {
        return false;
    }




    // ========== About score ==========
    /**
     * Increase sunk ships count.
     */
    public void increaseSunkShipsCount() {

    }


    /**
     * Retorna sunk ships count.
     * @return valor resultante
     */
    public int getSunkShipsCount() {
        return 0;
    }


    /**
     * Asigna sunk ships count.
     * @param sunkShipsCount valor de sunkShipsCount
     */
    public void setSunkShipsCount(int sunkShipsCount) {

    }




    // ========== About player info ==========
    /**
     * Retorna nickname.
     * @return valor resultante
     */
    public String getNickname() {
        return null;
    }


    /**
     * Retorna position board.
     * @return valor resultante
     */
    public Board getPositionBoard() {
        return null;
    }


    /**
     * Asigna position board.
     * @param positionBoard valor de positionBoard
     */
    public void setPositionBoard(Board positionBoard) {

    }
}