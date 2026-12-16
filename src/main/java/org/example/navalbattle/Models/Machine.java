package org.example.navalbattle.Models;

import java.util.ArrayList;
import java.util.Random;



public class Machine extends Player {
    private static final long serialUID = 1L;
    private ArrayList<Cell> availableTargets;


    public Machine() {
        super("Bot"); //Hereditary
    }


    private Random random = new Random();

    public void placeRandomFleet() {
        ArrayList<Ship> fleet = createFleet();
        Board board = getPositionBoard();

        for (Ship ship : fleet) {
            boolean placed = false;

            while (!placed) {
                int row = random.nextInt(board.getSize());
                int column = random.nextInt(board.getSize());

                Orientation orientation;

                if (random.nextBoolean()) {
                    orientation = Orientation.HORIZONTAL;
                } else {
                    orientation = Orientation.VERTICAL;
                }

                ship.place(row, column, orientation);

                if (board.placeShip(ship)) {
                    placed = true;
                } else {
                    ship.unplace();
                }
            }
        }
    }



    private ArrayList<Ship> createFleet() {
        ArrayList<Ship> fleet = new ArrayList<Ship>();

        fleet.add(new Ship("Aircraft Carrier", 4));

        for (int i = 0; i < 2; i++) {
            fleet.add(new Ship("Submarine", 3));
        }

        for (int i = 0; i < 3; i++) {
            fleet.add(new Ship("Destroyer", 2));
        }

        for (int i = 0; i < 4; i++) {
            fleet.add(new Ship("Frigate", 1));
        }

        return fleet;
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