package org.example.navalbattle.Models;

import java.io.Serializable;



public class Player implements Serializable {
    private static final long serialID = 1L;

    private String nickname;
    private Board positionBoard;
    private int sunkShipsCount;



    public Player(String nickname) {}




    // ========== About fleet ==========
    public void placeFleet(Board board) {

    }


    public boolean hasLost() {
        return false;
    }




    // ========== About score ==========
    public void increaseSunkShipsCount() {

    }


    public int getSunkShipsCount() {
        return 0;
    }


    public void setSunkShipsCount(int sunkShipsCount) {

    }




    // ========== About player info ==========
    public String getNickname() {
        return null;
    }


    public Board getPositionBoard() {
        return null;
    }


    public void setPositionBoard(Board positionBoard) {

    }
}