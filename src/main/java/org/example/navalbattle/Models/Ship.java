package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



/**
 * Clase Ship.
 */
public class Ship implements Serializable {
    private static final long serialUID = 1L;

    private String name;
    private int size;
    private Orientation orientation;
    private int startRow;
    private int startColumn;
    private boolean placed;
    private ArrayList<ShipComponent> components;



    /**
     * Constructor de la clase.
     * @param name valor de name
     * @param size valor de size
     */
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
    /**
     * Place.
     * @param startRow valor de startRow
     * @param startColumn valor de startColumn
     * @param orientation valor de orientation
     */
    public void place(int startRow, int startColumn, Orientation orientation) {
        this.startRow = startRow;
        this.startColumn = startColumn;
        this.orientation = orientation;
        this.placed = true;
        buildComponents();
    }


    /**
     * Unplace.
     */
    public void unplace() {
        this.components.clear();
        this.startRow = -1;
        this.startColumn = -1;
        this.placed = false;
    }


    /**
     * Rotate.
     */
    public void rotate() {
        if (placed) {
            return;
        }
        orientation = orientation.opposite();
    }


    /**
     * Indica si placed.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isPlaced() {
        return placed;
    }




    // ========== About state ==========
    /**
     * Indica si sunk.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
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


    /**
     * Count hit components.
     * @return valor resultante
     */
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
    /**
     * Build components.
     */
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
    /**
     * Retorna name.
     * @return valor resultante
     */
    public String getName() {
        return name;
    }

    /**
     * Retorna size.
     * @return valor resultante
     */
    public int getSize() {
        return size;
    }

    /**
     * Retorna orientation.
     * @return valor resultante
     */
    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Retorna start row.
     * @return valor resultante
     */
    public int getStartRow() {
        return startRow;
    }

    /**
     * Retorna start column.
     * @return valor resultante
     */
    public int getStartColumn() {
        return startColumn;
    }

    /**
     * Retorna components.
     * @return valor resultante
     */
    public ArrayList<ShipComponent> getComponents() {
        return components;
    }
}