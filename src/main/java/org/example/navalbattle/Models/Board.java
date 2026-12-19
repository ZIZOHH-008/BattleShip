package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;




/**
 * Clase Board.
 */
public class Board implements Serializable {
    private static final long serialVersionUID = 1L;

    private int size;
    private Cell[][] cells;
    private ArrayList<Ship> ships;


    /**
     * Constructor de la clase.
     * @param size parámetro size
     */
    public Board(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        this.ships = new ArrayList<Ship>();

        initializeCells();
    }


    /**
     * Initialize cells.
     */
    private void initializeCells() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                cells[row][column] = new Cell(row, column);
            }
        }
    }





    // ========== About ship placement ==========
    /**
     * Can place ship.
     * @param ship parámetro ship
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean canPlaceShip(Ship ship) {
        if (ship == null || !ship.isPlaced()) {
            return false;
        }
        ArrayList<ShipComponent> components = ship.getComponents();

        if (components.size() != ship.getSize()) {
            return false;
        }

        for (int i = 0; i < components.size(); i++) {
            ShipComponent component = components.get(i);

            int row = component.getRow();
            int column = component.getColumn();

            if (!isInsideBounds(row, column)) {
                return false;
            }

            if (cells[row][column].hasShip()) {
                return false;
            }
        }
        return true;
    }



    /**
     * Validate placement.
     * @param ship parámetro ship
     */
    public void validatePlacement(Ship ship) {
        if (ship == null || !ship.isPlaced()) {
            throw new InvalidPlace("Select a ship first.");
        }

        for (ShipComponent component : ship.getComponents()) {
            int row = component.getRow();
            int column = component.getColumn();

            if (!isInsideBounds(row, column)) {
                throw new InvalidPlace("The ship goes outside the board.");
            }

            if (cells[row][column].hasShip()) {
                throw new InvalidPlace("Ships cannot overlap.");
            }
        }
    }



    /**
     * Place ship.
     * @param ship parámetro ship
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean placeShip(Ship ship) {
        if (!canPlaceShip(ship)) {
            return false;
        }
        ArrayList<ShipComponent> components = ship.getComponents();

        for (int i = 0; i < components.size(); i++) {
            ShipComponent component = components.get(i);

            int row = component.getRow();
            int column = component.getColumn();

            cells[row][column].attachShipComponent(component);
        }
        ships.add(ship);
        return true;
    }



    /**
     * Remove ship.
     * @param ship parámetro ship
     */
    public void removeShip(Ship ship) {
        if (ship == null || !ships.contains(ship)) {
            return;
        }

        ArrayList<ShipComponent> components = ship.getComponents();

        for (int i = 0; i < components.size(); i++) {
            ShipComponent component = components.get(i);

            int row = component.getRow();
            int column = component.getColumn();

            if (isInsideBounds(row, column)) {
                Cell cell = cells[row][column];

                if (cell.getShipComponent() == component) {
                    cell.detachShipComponent();
                }
            }
        }
        ships.remove(ship);
        ship.unplace();
    }



    /**
     * Clear board.
     */
    public void clearBoard() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                cells[row][column].detachShipComponent();
            }
        }
        for (int i = 0; i < ships.size(); i++) {
            ships.get(i).unplace();
        }
        ships.clear();
    }





    // ========== About board information ==========
    /**
     * Indica si inside bounds.
     * @param row parámetro row
     * @param column parámetro column
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isInsideBounds(int row, int column) {
        return row >= 0 && row < size
                && column >= 0 && column < size;
    }


    /**
     * Obtiene cell.
     * @param row parámetro row
     * @param column parámetro column
     * @return resultado de la operación
     */
    public Cell getCell(int row, int column) {
        if (!isInsideBounds(row, column)) {
            return null;
        }

        return cells[row][column];
    }


    /**
     * Obtiene ships.
     * @return resultado de la operación
     */
    public ArrayList<Ship> getShips() {
        return ships;
    }


    /**
     * Obtiene size.
     * @return valor numérico resultante
     */
    public int getSize() {
        return size;
    }
}