package org.example.navalbattle.Models;

import java.io.Serializable;



public class Player implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nickname;
    private Board positionBoard;
    private int sunkShipsCount;



    public Player(String nickname) {
        this.nickname = nickname;
        this.positionBoard = new Board(10);
        this.sunkShipsCount = 0;
    }


    public void incrementSunkShipsCount() {
        sunkShipsCount++;
    }





    // ========== About fleet ==========
    public boolean placeFleet() {
        return positionBoard.getShips().size() == 10;
    }




    // ========== About game state ==========
    public boolean hasLost() {
        return sunkShipsCount == 10;
    }


    public void increaseSunkShipsCount() {
        sunkShipsCount++;
    }


    public int getSunkShipsCount() {
        return sunkShipsCount;
    }


    public void setSunkShipsCount(int sunkShipsCount) {
        this.sunkShipsCount = sunkShipsCount;
    }




    // ========== About player information ==========
    public String getNickname() {
        return nickname;
    }

    public Board getPositionBoard() {
        return positionBoard;
    }

    public void setPositionBoard(Board positionBoard) {
        this.positionBoard = positionBoard;
    }

}