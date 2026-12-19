package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



public class Ship implements Serializable {
    private static final long serialUID = 1L;

    private String name;
    private int size;
    private Orientation orientation;
    private int startRow;
    private int startColumn;
    private boolean placed;
    private ArrayList<ShipComponent> components;



    public Ship(String name, int size) {
        this.name = name;
        this.size = size;
        this.orientation = Orientation.HORIZONTAL;
        this.startRow = -1;
        this.startColumn = -1;
        this.placed = false;
        this.components = new ArrayList<ShipComponent>();
    }



    // ========== About ship's place ==========
    public void place(int startRow, int startColumn, Orientation orientation) {
        this.startRow = startRow;
        this.startColumn = startColumn;
        this.orientation = orientation;
        this.placed = true;
        buildComponents();
    }


    public void unplace() {
        this.components.clear();
        this.startRow = -1;
        this.startColumn = -1;
        this.placed = false;
    }


    public void rotate() {
        if (placed) {
            return;
        }
        orientation = orientation.opposite();
    }


    public boolean isPlaced() {
        return placed;
    }




    // ========== About state ==========
    public boolean isSunk() {
        if (components.isEmpty()) {
            return false;
        }

        for (int i = 0; i < components.size(); i++) {
            ShipComponent component = components.get(i);
            if (!component.isHit()) {
                return false;
            }
        }
        return true;
    }


    public int countHitComponents() {
        int hitCount = 0;

        for (int i = 0; i < components.size(); i++) {
            ShipComponent component = components.get(i);
            if (component.isHit()) {
                hitCount = hitCount + 1;
            }
        }
        return hitCount;
    }




    // ========== About components ==========
    private void buildComponents() {
        components.clear();

        for (int i = 0; i < size; i++) {
            int componentRow = startRow + i * orientation.getRowStep();
            int componentColumn = startColumn + i * orientation.getColumnStep();
            ShipComponent component = new ShipComponent(this, componentRow, componentColumn);
            components.add(component);
        }
    }




    // ========== About ship info ==========
    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public int getStartRow() {
        return startRow;
    }

    public int getStartColumn() {
        return startColumn;
    }

    public ArrayList<ShipComponent> getComponents() {
        return components;
    }
}