package org.example.navalbattle.Models;

import org.example.navalbattle.Utils.TurnQueue;

import java.io.Serializable;

/**
 * Class Game.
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
     * Creates a new instance.
     * @param player the player value
     * @param machine the machine value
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
     * Processes a player shot.
     * @param row the row value
     * @param column the column value
     * @return operation result
     * @throws InvalidShot if an error occurs during the operation
     * @throws GameOver if an error occurs during the operation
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
     * Processes a machine shot.
     * @return operation result
     * @throws InvalidShot if an error occurs during the operation
     * @throws GameOver if an error occurs during the operation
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
     * @param target the target value
     * @param shooter the shooter value
     */
    private void checkWinner(Player target, Player shooter) {

        if (target.getSunkShipsCount() == TOTAL_SHIPS) {
            finished = true;
            winner = shooter;
        }
    }






    // ========== About game info ==========
    /**
     * Gets player.
     * @return operation result
     */
    public Player getPlayer() {
        return player;
    }


    /**
     * Gets machine.
     * @return operation result
     */
    public Machine getMachine() {
        return machine;
    }


    /**
     * Gets current player.
     * @return operation result
     */
    public Player getCurrentPlayer() {
        return turnQueue.getCurrentPlayer();
    }


    /**
     * Checks whether finished.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isFinished() {
        return finished;
    }


    /**
     * Gets winner.
     * @return operation result
     */
    public Player getWinner() {
        return winner;
    }


    /**
     * Gets sunk ship.
     * @param target the target value
     * @return operation result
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