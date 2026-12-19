package org.example.navalbattle.Models;

import org.example.navalbattle.Utils.TurnQueue;

import java.io.Serializable;

/**
 * Clase Game.
 */
public class Game implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final int TOTAL_SHIPS = 10;

    private Player player;
    private Machine machine;
    private Board machineBoard;
    private TurnQueue turnQueue;

    private boolean started;
    private boolean finished;
    private Player winner;



    /**
     * Constructor de la clase.
     * @param player parámetro player
     * @param machine parámetro machine
     */
    public Game(Player player, Machine machine) {

        if (player == null || machine == null) {
            throw new IllegalArgumentException("Players cannot be null.");
        }

        this.player = player;
        this.machine = machine;
        this.machineBoard = machine.getPositionBoard();

        this.turnQueue = new TurnQueue();
        this.turnQueue.initialize(player, machine);

        machine.initializeTargets(player.getPositionBoard());

        this.started = true;
        this.finished = false;
        this.winner = null;
    }






    // ========== About game flow ==========
    /**
     * Player shoot.
     * @param row parámetro row
     * @param column parámetro column
     * @return resultado de la operación
     * @throws InvalidShot si ocurre un error durante la operación
     * @throws GameOver si ocurre un error durante la operación
     */
    public ShotResult playerShoot(int row, int column) throws InvalidShot, GameOver {
        if (finished) {
            throw new GameOver("The game has already finished.");
        }

        if (turnQueue.getCurrentPlayer() != player) {
            throw new InvalidShot("It is not your turn.");
        }

        Cell cell = machineBoard.getCell(row, column);

        if (cell == null || cell.isShot()) {
            throw new InvalidShot("This cell has already been shot.");
        }

        ShotResult result = cell.receiveShot();

        if (result == ShotResult.SUNK) {
            machine.incrementSunkShipsCount();
        }

        checkWinner(machine, player);

        if (!finished && !result.allowsAnotherShot()) {
            turnQueue.nextTurn();
        }

        return result;
    }



    /**
     * Machine shoot.
     * @return resultado de la operación
     * @throws InvalidShot si ocurre un error durante la operación
     * @throws GameOver si ocurre un error durante la operación
     */
    public ShotResult machineShoot() throws InvalidShot, GameOver {

        if (finished) {
            throw new GameOver("The game has already finished.");
        }

        if (turnQueue.getCurrentPlayer() != machine) {
            throw new InvalidShot("It is not the machine's turn.");
        }

        ShotResult result = machine.shoot();

        if (result == ShotResult.SUNK) {
            player.incrementSunkShipsCount();
        }

        checkWinner(player, machine);

        if (!finished && !result.allowsAnotherShot()) {
            turnQueue.nextTurn();
        }

        return result;
    }



    /**
     * Check winner.
     * @param target parámetro target
     * @param shooter parámetro shooter
     */
    private void checkWinner(Player target, Player shooter) {

        if (target.getSunkShipsCount() == TOTAL_SHIPS) {
            finished = true;
            winner = shooter;
        }
    }






    // ========== About game info ==========
    /**
     * Obtiene player.
     * @return resultado de la operación
     */
    public Player getPlayer() {
        return player;
    }


    /**
     * Obtiene machine.
     * @return resultado de la operación
     */
    public Machine getMachine() {
        return machine;
    }


    /**
     * Obtiene current player.
     * @return resultado de la operación
     */
    public Player getCurrentPlayer() {
        return turnQueue.getCurrentPlayer();
    }


    /**
     * Indica si finished.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isFinished() {
        return finished;
    }


    /**
     * Obtiene winner.
     * @return resultado de la operación
     */
    public Player getWinner() {
        return winner;
    }


    /**
     * Obtiene sunk ship.
     * @param target parámetro target
     * @return resultado de la operación
     */
    public Ship getSunkShip(Player target) {
        for (Ship ship : target.getPositionBoard().getShips()) {
            if (ship.isSunk()) {
                return ship;
            }
        }
        return null;
    }
}