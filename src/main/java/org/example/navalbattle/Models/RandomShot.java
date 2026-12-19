package org.example.navalbattle.Models;

import java.util.ArrayList;
import java.util.Random;


/**
 * Clase RandomShot.
 */
public class RandomShot implements IShootStrategy {
    private static final long serialVersionUID = 1L;
    private Random random = new Random();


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
        int index = random.nextInt(availableTargets.size());
        return availableTargets.get(index);
    }


    @Override
    /**
     * Update last shot.
     * @param lastTarget parámetro lastTarget
     * @param result parámetro result
     */
    public void updateLastShot(Cell lastTarget, ShotResult result) {}
}
