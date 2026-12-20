package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;


/**
 * Interface IShootStrategy.
 */
public interface IShootStrategy extends Serializable {
    Cell selectTarget(ArrayList<Cell> availableTargets);

    void updateLastShot(Cell lastTarget, ShotResult result);
}
