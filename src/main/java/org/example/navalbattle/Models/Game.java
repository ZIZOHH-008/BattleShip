package org.example.navalbattle.Models;

import org.example.navalbattle.Utils.MoveStack;
import org.example.navalbattle.Utils.TurnQueue;

import java.io.Serializable;



/**
 * Clase Game.
 */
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


    /**
     * Constructor de la clase.
     * @param player valor de player
     * @param machine valor de machine
     */
    public Game(Player player, Machine machine) {

    }




    // ========== About game flow ==========
    /**
     * Start.
     */
    public void start() {

    }


    /**
     * Player shoot.
     * @param row valor de row
     * @param column valor de column
     * @return valor resultante
     * @throws InvalidShot si ocurre un error de invalid shot
     */
    public ShotResult playerShoot(int row, int column) throws InvalidShot {
        return null;
    }


    /**
     * Machine shoot.
     * @return valor resultante
     * @throws InvalidShot si ocurre un error de invalid shot
     */
    public ShotResult machineShoot() throws InvalidShot{
        return null;
    }


    /**
     * Pass turn.
     */
    public void passTurn() {

    }


    /**
     * Check game over.
     */
    public void checkGameOver() {

    }





    // ========== About game info ==========
    /**
     * Indica si started.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isStarted() {
        return false;
    }


    /**
     * Indica si finished.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isFinished() {
        return false;
    }


    /**
     * Indica si player turn.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isPlayerTurn() {
        return false;
    }


    /**
     * Retorna winner.
     * @return valor resultante
     */
    public Player getWinner() {
        return null;
    }


    /**
     * Retorna player.
     * @return valor resultante
     */
    public Player getPlayer() {
        return null;
    }


    /**
     * Retorna machine.
     * @return valor resultante
     */
    public Machine getMachine() {
        return null;
    }


    /**
     * Retorna machine board.
     * @return valor resultante
     */
    public Board getMachineBoard()  {
        return null;
    }


    /**
     * Retorna turn queue.
     * @return valor resultante
     */
    public TurnQueue getTurnQueue() {
        return null;
    }


    /**
     * Retorna move stack.
     * @return valor resultante
     */
    public MoveStack getMoveStack() {
        return null;
    }


}