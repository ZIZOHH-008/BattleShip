package org.example.navalbattle.Models;
import java.util.ArrayList;
import java.util.Random;



/**
 * Clase AdjacentShot.
 */
public class AdjacentShot implements IShootStrategy {
    private static final long serialVersionUID = 1L;

    private Random random = new Random();
    private ArrayList<Cell> hitTargets = new ArrayList<Cell>();
    private boolean directionKnown;
    private boolean horizontal;




    @Override
    /**
     * Select target.
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    public Cell selectTarget(ArrayList<Cell> availableTargets) {
        if (availableTargets == null || availableTargets.isEmpty()) {
            return null;
        }

        if (hitTargets.isEmpty()) {
            return selectRandomTarget(availableTargets);
        }

        if (directionKnown) {
            return selectAlongDirection(availableTargets);
        }

        return selectAdjacentTarget(availableTargets);
    }





    /**
     * Select adjacent target.
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    private Cell selectAdjacentTarget(ArrayList<Cell> availableTargets) {
        Cell firstHit = hitTargets.get(0);

        ArrayList<Cell> adjacentTargets = new ArrayList<Cell>();

        for (Cell cell : availableTargets) {
            int rowDifference = Math.abs(cell.getRow() - firstHit.getRow());
            int columnDifference = Math.abs(cell.getColumn() - firstHit.getColumn());

            if (rowDifference + columnDifference == 1) {
                adjacentTargets.add(cell);
            }
        }

        if (adjacentTargets.isEmpty()) {
            hitTargets.clear();
            directionKnown = false;
            return selectRandomTarget(availableTargets);
        }

        int index = random.nextInt(adjacentTargets.size());
        return adjacentTargets.get(index);
    }






    /**
     * Select along direction.
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    private Cell selectAlongDirection(ArrayList<Cell> availableTargets) {
        int minimum = Integer.MAX_VALUE;
        int maximum = Integer.MIN_VALUE;
        int fixedPosition;

        if (horizontal) {
            fixedPosition = hitTargets.get(0).getRow();

            for (Cell cell : hitTargets) {
                int column = cell.getColumn();

                minimum = Math.min(minimum, column);
                maximum = Math.max(maximum, column);
            }

            Cell leftTarget = findTargetAt(fixedPosition, minimum - 1, availableTargets);
            Cell rightTarget = findTargetAt(fixedPosition, maximum + 1, availableTargets);

            return selectAvailableEnd(leftTarget, rightTarget, availableTargets);

        } else {
            fixedPosition = hitTargets.get(0).getColumn();

            for (Cell cell : hitTargets) {
                int row = cell.getRow();
                minimum = Math.min(minimum, row);
                maximum = Math.max(maximum, row);
            }

            Cell upperTarget = findTargetAt(minimum - 1, fixedPosition, availableTargets);
            Cell lowerTarget = findTargetAt(maximum + 1, fixedPosition, availableTargets);

            return selectAvailableEnd(upperTarget, lowerTarget, availableTargets);
        }
    }





    /**
     * Find target at.
     * @param row parámetro row
     * @param column parámetro column
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    private Cell findTargetAt(int row, int column, ArrayList<Cell> availableTargets) {
        for (Cell cell : availableTargets) {
            if (cell.getRow() == row && cell.getColumn() == column) {
                return cell;
            }
        }

        return null;
    }





    /**
     * Select available end.
     * @param firstTarget parámetro firstTarget
     * @param secondTarget parámetro secondTarget
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    private Cell selectAvailableEnd(Cell firstTarget, Cell secondTarget, ArrayList<Cell> availableTargets) {
        ArrayList<Cell> availableEnds = new ArrayList<Cell>();

        if (firstTarget != null) {
            availableEnds.add(firstTarget);
        }

        if (secondTarget != null) {
            availableEnds.add(secondTarget);
        }

        if (availableEnds.isEmpty()) {
            hitTargets.clear();
            directionKnown = false;

            return selectRandomTarget(availableTargets);
        }
        int index = random.nextInt(availableEnds.size());

        return availableEnds.get(index);
    }







    /**
     * Select random target.
     * @param availableTargets parámetro availableTargets
     * @return resultado de la operación
     */
    private Cell selectRandomTarget(ArrayList<Cell> availableTargets) {
        if (availableTargets.isEmpty()) {
            return null;
        }
        int index = random.nextInt(availableTargets.size());

        return availableTargets.get(index);
    }







    @Override
    /**
     * Update last shot.
     * @param lastTarget parámetro lastTarget
     * @param result parámetro result
     */
    public void updateLastShot(Cell lastTarget, ShotResult result) {

        if (result == ShotResult.SUNK) {
            hitTargets.clear();
            directionKnown = false;
            return;
        }

        if (result == ShotResult.WATER) {
            return;
        }

        if (result == ShotResult.HIT) {

            if (hitTargets.isEmpty()) {
                hitTargets.add(lastTarget);
                return;
            }
            Cell firstHit = hitTargets.get(0);

            if (!directionKnown) {

                if (firstHit.getRow() == lastTarget.getRow()) {
                    horizontal = true;
                    directionKnown = true;
                    hitTargets.add(lastTarget);

                } else if (firstHit.getColumn() == lastTarget.getColumn()) {
                    horizontal = false;
                    directionKnown = true;
                    hitTargets.add(lastTarget);
                }

            } else {
                hitTargets.add(lastTarget);
            }
        }
    }
}


