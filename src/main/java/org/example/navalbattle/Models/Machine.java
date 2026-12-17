package org.example.navalbattle.Models;

import java.util.ArrayList;
import java.util.Random;



public class Machine extends Player {
    private static final long serialVersionUID = 1L;
    private ArrayList<Cell> availableTargets;
    private IShootStrategy shootStrategy;
    private Cell lastTarget;
    private Random random = new Random();



    public Machine() {
        super("Bot");

        availableTargets = new ArrayList<Cell>();
        shootStrategy = new RandomShot();  //By default, it’s random
        //On showGameView of PositionController, switch to thinking AI
    }




    // ======= About fleets ========
    private ArrayList<Ship> createFleet() {
        ShipFactory shipFactory = new ShipFactory();
        return shipFactory.createFleet();
    }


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





    // ======= About fleets ========
    public ShotResult shoot() {
        Cell target = shootStrategy.selectTarget(availableTargets);

        if (target == null) {
            throw new InvalidShot("No available targets.");
        }

        availableTargets.remove(target);
        lastTarget = target;

        ShotResult result = target.receiveShot();
        shootStrategy.updateLastShot(target, result);

        return result;
    }



    public void setShootStrategy(IShootStrategy shootStrategy) {
        if (shootStrategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null.");
        }

        this.shootStrategy = shootStrategy;
    }



    public void initializeTargets(Board targetBoard) {
        availableTargets.clear();

        for (int row = 0; row < targetBoard.getSize(); row++) {
            for (int column = 0; column < targetBoard.getSize(); column++) {
                availableTargets.add(targetBoard.getCell(row, column));
            }
        }
    }


    public Cell getLastTarget() {
        return lastTarget;
    }
}