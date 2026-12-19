package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



/**
 * Clase Board.
 */
public class Board implements Serializable {

    private static final long serialID = 1L;
    private static final int BOARD_SIZE = 10;

    private Cell[][] grid;
    private ArrayList<Ship> ships;


    /**
     * Constructor de la clase.
     */
    public Board() {}



    // ========== About ship's place ==========
    /**
     * Can place ship.
     * @param ship valor de ship
     * @param row valor de row
     * @param column valor de column
     * @param orientation valor de orientation
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean canPlaceShip(Ship ship, int row, int column, Orientation orientation) {
        return false;
    }


    /**
     * Place ship.
     * @param ship valor de ship
     * @param row valor de row
     * @param column valor de column
     * @param orientation valor de orientation
     * @throws InvalidPlace si ocurre un error de invalid place
     */
    public void placeShip(Ship ship, int row, int column, Orientation orientation) throws InvalidPlace {

    }


    /**
     * Remove ship.
     * @param ship valor de ship
     */
    public void removeShip(Ship ship) {

    }


    /**
     * Clear board.
     */
    public void clearBoard() {

    }




    // ========== About shots ==========
    /**
     * Receive shot.
     * @param row valor de row
     * @param column valor de column
     * @return valor resultante
     * @throws InvalidShot si ocurre un error de invalid shot
     */
    public ShotResult receiveShot(int row, int column) throws InvalidShot {
        return null;
    }


    /**
     * Indica si already shot.
     * @param row valor de row
     * @param column valor de column
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isAlreadyShot(int row, int column) {
        return false;
    }




    // ========== About board info ==========
    /**
     * Indica si inside bounds.
     * @param row valor de row
     * @param column valor de column
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isInsideBounds(int row, int column) {
        return false;
    }


    /**
     * Retorna cell.
     * @param row valor de row
     * @param column valor de column
     * @return valor resultante
     */
    public Cell getCell(int row, int column) {
        return null;
    }


    /**
     * Retorna ships.
     * @return valor resultante
     */
    public ArrayList<Ship> getShips() {
        return null;
    }


    /**
     * Retorna size.
     * @return valor resultante
     */
    public int getSize() {
        return 0;
    }


    /**
     * Count sunk ships.
     * @return valor resultante
     */
    public int countSunkShips() {
        return 0;
    }


    /**
     * Are all ships sunk.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean areAllShipsSunk() {
        return false;
    }


}