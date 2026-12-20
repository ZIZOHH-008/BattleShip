package org.example.navalbattle.Models;

import java.io.Serializable;



/**
 * Class Player.
 */
public class Player implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nickname;
    private Board positionBoard;
    private int sunkShipsCount;



    /**
     * Creates a new instance.
     * @param nickname the nickname value
     */
    public Player(String nickname) {
        this.nickname = nickname;
        this.positionBoard = new Board(10);
        this.sunkShipsCount = 0;
    }




    // ========== About fleet ==========
    /**
     * Place fleet.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean placeFleet() {
        return positionBoard.getShips().size() == 10;
    }




    // ========== About game state ==========
    /**
     * Gets sunk ships count.
     * @return resulting numeric value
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
     * Gets nickname.
     * @return resulting string
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * Gets position board.
     * @return operation result
     */
    public Board getPositionBoard() {
        return positionBoard;
    }

}