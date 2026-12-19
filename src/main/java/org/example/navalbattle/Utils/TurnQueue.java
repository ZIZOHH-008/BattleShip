package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;

import java.io.Serializable;
import java.util.Queue;



import java.io.Serializable;
import java.util.LinkedList;
import java.util.Queue;



/**
 * Clase TurnQueue.
 */
public class TurnQueue implements Serializable {
    private static final long serialVersionUID = 1L;

    private Queue<Player> turns;


    /**
     * Turn queue.
     */
    public TurnQueue() {
        turns = new LinkedList<Player>();
    }


    /**
     * Initialize.
     * @param player parámetro player
     * @param machine parámetro machine
     */
    public void initialize(Player player, Machine machine) {
        turns.clear();
        turns.add(player);
        turns.add(machine);
    }





    // ========== Operations ==========
    /**
     * Next turn.
     */
    public void nextTurn() {
        Player currentPlayer = turns.poll();

        if (currentPlayer != null) {
            turns.add(currentPlayer);
        }
    }



    /**
     * Obtiene current player.
     * @return resultado de la operación
     */
    public Player getCurrentPlayer() {
        return turns.peek();
    }
}