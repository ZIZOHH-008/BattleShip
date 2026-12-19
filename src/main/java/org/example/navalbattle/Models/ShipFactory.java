package org.example.navalbattle.Models;

import java.util.ArrayList;


public class ShipFactory {
    private static final int CARRIER_SIZE = 4;
    private static final int SUBMARINE_SIZE = 3;
    private static final int DESTROYER_SIZE = 2;
    private static final int FRIGATE_SIZE = 1;


    public ShipFactory() {}



    // ========== About each ship ==========
    public Ship createCarrier() {
        return null;
    }


    public Ship createSubmarine() {
        return null;
    }


    public Ship createDestroyer() {
        return null;
    }


    public Ship createFrigate() {
        return null;
    }




    // ========== About Fleet ==========
    public ArrayList<Ship> createFleet() { return null; }
}