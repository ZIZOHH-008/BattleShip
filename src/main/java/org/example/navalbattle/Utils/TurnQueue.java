package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Player;

import java.io.Serializable;
import java.util.Queue;



/**
 * Clase TurnQueue.
 */
public class TurnQueue implements Serializable {
    private static final long serialUID = 1L;
    private Queue<Player> turns;


    /**
     * Turn queue.
     */
    public TurnQueue() {}



    // ========== About operations ==========
    /**
     * Add player.
     * @param player valor de player
     */
    public void addPlayer(Player player) {

    }


    /**
     * Pass turn.
     */
    public void passTurn() {

    }


    /**
     * Clear.
     */
    public void clear() {

    }




    // ========== About queue info ==========
    /**
     * Retorna current player.
     * @return valor resultante
     */
    public Player getCurrentPlayer() {
        return null;
    }


    /**
     * Indica si empty.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isEmpty() {
        return false;
    }


    /**
     * Size.
     * @return valor resultante
     */
    public int size() {
        return 0;
    }
}