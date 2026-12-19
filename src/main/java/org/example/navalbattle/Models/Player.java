package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Clase Player.
 */
public class Player implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nickname;
    private Board positionBoard;
    private int sunkShipsCount;



    /**
     * Constructor de la clase.
     * @param nickname parámetro nickname
     */
    public Player(String nickname) {
        this.nickname = nickname;
        this.positionBoard = new Board(10);
        this.sunkShipsCount = 0;
    }




    // ========== About fleet ==========
    /**
     * Place fleet.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean placeFleet() {
        return positionBoard.getShips().size() == 10;
    }




    // ========== About game state ==========
    /**
     * Obtiene sunk ships count.
     * @return valor numérico resultante
     */
    public int getSunkShipsCount() {
        return sunkShipsCount;
    }

    /**
     * Increment sunk ships count.
     */
    public void incrementSunkShipsCount() {
        sunkShipsCount++;
    }




    // ========== About player information ==========
    /**
     * Obtiene nickname.
     * @return cadena resultante
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * Obtiene position board.
     * @return resultado de la operación
     */
    public Board getPositionBoard() {
        return positionBoard;
    }

}