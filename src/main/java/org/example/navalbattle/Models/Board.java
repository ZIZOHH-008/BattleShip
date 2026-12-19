package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



public class Board implements Serializable {

    private static final long serialID = 1L;
    private static final int BOARD_SIZE = 10;

    private Cell[][] grid;
    private ArrayList<Ship> ships;


    public Board() {}



    // ========== About ship's place ==========
    public boolean canPlaceShip(Ship ship, int row, int column, Orientation orientation) {
        return false;
    }


    public void placeShip(Ship ship, int row, int column, Orientation orientation) throws InvalidPlace {

    }


    public void removeShip(Ship ship) {

    }


    public void clearBoard() {

    }




    // ========== About shots ==========
    public ShotResult receiveShot(int row, int column) throws InvalidShot {
        return null;
    }


    public boolean isAlreadyShot(int row, int column) {
        return false;
    }




    // ========== About board info ==========
    public boolean isInsideBounds(int row, int column) {
        return false;
    }


    public Cell getCell(int row, int column) {
        return null;
    }


    public ArrayList<Ship> getShips() {
        return null;
    }


    public int getSize() {
        return 0;
    }


    public int countSunkShips() {
        return 0;
    }


    public boolean areAllShipsSunk() {
        return false;
    }


}