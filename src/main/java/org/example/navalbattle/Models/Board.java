package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;




public class Board implements Serializable {
    private static final long serialVersionUID = 1L;

    private int size;
    private Cell[][] cells;
    private ArrayList<Ship> ships;


    public Board(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        this.ships = new ArrayList<Ship>();

        initializeCells();
    }


    private void initializeCells() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                cells[row][column] = new Cell(row, column);
            }
        }
    }





    // ========== About ship placement ==========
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
    public boolean isInsideBounds(int row, int column) {
        return row >= 0 && row < size
                && column >= 0 && column < size;
    }


    public Cell getCell(int row, int column) {
        if (!isInsideBounds(row, column)) {
            return null;
        }

        return cells[row][column];
    }


    public ArrayList<Ship> getShips() {
        return ships;
    }


    public int getSize() {
        return size;
    }
}