package org.example.navalbattle.Models;

import java.util.ArrayList;



/**
 * Clase ShipFactory.
 */
public class ShipFactory {
    private static final int CARRIER_SIZE = 4;
    private static final int SUBMARINE_SIZE = 3;
    private static final int DESTROYER_SIZE = 2;
    private static final int FRIGATE_SIZE = 1;

    /**
     * Ship factory.
     */
    public ShipFactory() {}

    // ========== About each ship ==========
    /**
     * Create carrier.
     * @return resultado de la operación
     */
    public Ship createCarrier() {
        return new Ship("Aircraft Carrier", CARRIER_SIZE);
    }

    /**
     * Create submarine.
     * @return resultado de la operación
     */
    public Ship createSubmarine() {
        return new Ship("Submarine", SUBMARINE_SIZE);
    }

    /**
     * Create destroyer.
     * @return resultado de la operación
     */
    public Ship createDestroyer() {
        return new Ship("Destroyer", DESTROYER_SIZE);
    }

    /**
     * Create frigate.
     * @return resultado de la operación
     */
    public Ship createFrigate() {
        return new Ship("Frigate", FRIGATE_SIZE);
    }

    // ========== About Fleet ==========
    /**
     * Create fleet.
     * @return resultado de la operación
     */
    public ArrayList<Ship> createFleet() {
        ArrayList<Ship> fleet = new ArrayList<Ship>();

        fleet.add(createCarrier());

        for (int i = 0; i < 2; i++) {
            fleet.add(createSubmarine());
        }

        for (int i = 0; i < 3; i++) {
            fleet.add(createDestroyer());
        }

        for (int i = 0; i < 4; i++) {
            fleet.add(createFrigate());
        }

        return fleet;
    }
}
