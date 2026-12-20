package org.example.navalbattle.Models;

import java.util.ArrayList;
import java.util.Random;


/**
 * Class RandomShot.
 */
public class RandomShot implements IShootStrategy {
    private static final long serialVersionUID = 1L;
    private Random random = new Random();


    @Override
    /**
     * Select target.
     * @param availableTargets the availableTargets value
     * @return operation result
     */
    public Cell selectTarget(ArrayList<Cell> availableTargets) {
        if (availableTargets == null || availableTargets.isEmpty()) {
            return null;
        }
        int index = random.nextInt(availableTargets.size());
        return availableTargets.get(index);
    }


    @Override
    /**
     * Update last shot.
     * @param lastTarget the lastTarget value
     * @param result the result value
     */
    public void updateLastShot(Cell lastTarget, ShotResult result) {}
}
