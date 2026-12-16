package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;

import java.io.Serializable;
import java.util.Queue;



import java.io.Serializable;
import java.util.LinkedList;
import java.util.Queue;


public class TurnQueue implements Serializable {
    private static final long serialVersionUID = 1L;

    private Queue<Player> turns;


    public TurnQueue() {
        turns = new LinkedList<Player>();
    }


    public void initialize(Player player, Machine machine) {
        turns.clear();
        turns.add(player);
        turns.add(machine);
    }







    // ========== About operations ==========
    public void addPlayer(Player player) {

    }


    public void nextTurn() {
        Player currentPlayer = turns.poll();

        if (currentPlayer != null) {
            turns.add(currentPlayer);
        }
    }


    public void clear() {

    }




    // ========== About queue info ==========
    public Player getCurrentPlayer() {
        return turns.peek();
    }


    public boolean isEmpty() {
        return false;
    }


    public int size() {
        return 0;
    }
}