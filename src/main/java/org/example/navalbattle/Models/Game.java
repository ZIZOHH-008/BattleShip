package org.example.navalbattle.Models;

import org.example.navalbattle.Utils.MoveStack;
import org.example.navalbattle.Utils.TurnQueue;

import java.io.Serializable;



public class Game implements Serializable {
    private static final long serialUID = 1L;

    private Player player;
    private Machine machine;
    private Board machineBoard;
    private TurnQueue turnQueue;
    private MoveStack moveStack;
    private boolean started;
    private boolean finished;
    private Player winner;


    public Game(Player player, Machine machine) {

    }




    // ========== About game flow ==========
    public void start() {

    }


    public ShotResult playerShoot(int row, int column) throws InvalidShot {
        return null;
    }


    public ShotResult machineShoot() throws InvalidShot{
        return null;
    }


    public void passTurn() {

    }


    public void checkGameOver() {

    }





    // ========== About game info ==========
    public boolean isStarted() {
        return false;
    }


    public boolean isFinished() {
        return false;
    }


    public boolean isPlayerTurn() {
        return false;
    }


    public Player getWinner() {
        return null;
    }


    public Player getPlayer() {
        return null;
    }


    public Machine getMachine() {
        return null;
    }


    public Board getMachineBoard()  {
        return null;
    }


    public TurnQueue getTurnQueue() {
        return null;
    }


    public MoveStack getMoveStack() {
        return null;
    }


}