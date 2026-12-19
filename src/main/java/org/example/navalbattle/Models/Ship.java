package org.example.navalbattle.Models;

import java.io.Serializable;
import java.util.ArrayList;



/**
 * Clase Ship.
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
     * Constructor de la clase.
     * @param name parámetro name
     * @param size parámetro size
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
     * @param startRow parámetro startRow
     * @param startColumn parámetro startColumn
     * @param orientation parámetro orientation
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
     * Obtiene name.
     * @return cadena resultante
     */
    public String getName() {
        return name;
    }

    /**
     * Obtiene size.
     * @return valor numérico resultante
     */
    public int getSize() {
        return size;
    }

    /**
     * Obtiene orientation.
     * @return resultado de la operación
     */
    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Obtiene start row.
     * @return valor numérico resultante
     */
    public int getStartRow() {
        return startRow;
    }

    /**
     * Obtiene start column.
     * @return valor numérico resultante
     */
    public int getStartColumn() {
        return startColumn;
    }

    /**
     * Obtiene components.
     * @return resultado de la operación
     */
    public ArrayList<ShipComponent> getComponents() {
        return components;
    }
}