package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



/**
 * Class Ship.
 */
public class Ship implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int size;
    private Orientation orientation;
    private int startRow;
    private int startColumn;
    private boolean placed;
    private ArrayList<ShipComponent> components;



    /**
     * Creates a new instance.
     * @param name the name value
     * @param size the size value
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
     * @param startRow the startRow value
     * @param startColumn the startColumn value
     * @param orientation the orientation value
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
     * Checks whether placed.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isPlaced() {
        return placed;
    }




    // ========== About state ==========
    /**
     * Checks whether sunk.
     * @return {@code true} if the condition is met; {@code false} otherwise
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
     * Gets name.
     * @return resulting string
     */
    public String getName() {
        return name;
    }

    /**
     * Gets size.
     * @return resulting numeric value
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets orientation.
     * @return operation result
     */
    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Gets start row.
     * @return resulting numeric value
     */
    public int getStartRow() {
        return startRow;
    }

    /**
     * Gets start column.
     * @return resulting numeric value
     */
    public int getStartColumn() {
        return startColumn;
    }

    /**
     * Gets components.
     * @return operation result
     */
    public ArrayList<ShipComponent> getComponents() {
        return components;
    }
}