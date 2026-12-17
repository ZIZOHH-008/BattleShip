package org.example.navalbattle.Models;

import java.util.ArrayList;
import java.util.Random;


public class RandomShot implements IShootStrategy {
    private static final long serialVersionUID = 1L;
    private Random random = new Random();


    @Override
    public Cell selectTarget(ArrayList<Cell> availableTargets) {
        if (availableTargets == null || availableTargets.isEmpty()) {
            return null;
        }
        int index = random.nextInt(availableTargets.size());
        return availableTargets.get(index);
    }


    @Override
    public void updateLastShot(Cell lastTarget, ShotResult result) {}
}
