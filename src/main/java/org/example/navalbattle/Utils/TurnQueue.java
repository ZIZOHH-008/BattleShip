package org.example.navalbattle.Utils;

import org.example.navalbattle.Models.Player;

import java.io.Serializable;
import java.util.Queue;



public class TurnQueue implements Serializable {
    private static final long serialUID = 1L;
    private Queue<Player> turns;


    public TurnQueue() {}



    // ========== About operations ==========
    public void addPlayer(Player player) {

    }


    public void passTurn() {

    }


    public void clear() {

    }




    // ========== About queue info ==========
    public Player getCurrentPlayer() {
        return null;
    }


    public boolean isEmpty() {
        return false;
    }


    public int size() {
        return 0;
    }
}