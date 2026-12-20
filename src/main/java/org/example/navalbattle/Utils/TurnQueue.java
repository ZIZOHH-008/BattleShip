package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;

import java.io.Serializable;
import java.util.Queue;



import java.io.Serializable;
import java.util.LinkedList;
import java.util.Queue;



/**
 * Class TurnQueue.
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
     * Initializes the controller.
     * @param player the player value
     * @param machine the machine value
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
     * Gets current player.
     * @return operation result
     */
    public Player getCurrentPlayer() {
        return turns.peek();
    }
}