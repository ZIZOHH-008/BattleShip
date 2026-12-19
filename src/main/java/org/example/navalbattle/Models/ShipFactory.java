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
     * @return valor resultante
     */
    public Ship createCarrier() {
        return null;
    }


    /**
     * Create submarine.
     * @return valor resultante
     */
    public Ship createSubmarine() {
        return null;
    }


    /**
     * Create destroyer.
     * @return valor resultante
     */
    public Ship createDestroyer() {
        return null;
    }


    /**
     * Create frigate.
     * @return valor resultante
     */
    public Ship createFrigate() {
        return null;
    }




    // ========== About Fleet ==========
    /**
     * Create fleet.
     * @return valor resultante
     */
    public ArrayList<Ship> createFleet() { return null; }
}