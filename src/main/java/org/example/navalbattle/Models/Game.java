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
        if (player == null || machine == null) {
            throw new IllegalArgumentException("Players cannot be null.");
        }

        this.player = player;
        this.machine = machine;
        this.machineBoard = machine.getPositionBoard();
        machine.placeRandomFleet();

        this.turnQueue = new TurnQueue();
        this.turnQueue.initialize(player, machine);

        machine.initializeTargets(player.getPositionBoard());

        this.moveStack = new MoveStack();

        this.started = true;
        this.finished = false;
        this.winner = null;
    }





    // ========== About game flow ==========
    public ShotResult shoot(int row, int column) throws InvalidShot {
        if (finished) {
            throw new InvalidShot("The game has already finished.");
        }

        Cell cell = machineBoard.getCell(row, column);

        if (cell == null || cell.isShot()) {
            throw new InvalidShot("This cell has already been shot.");
        }

        ShotResult result = cell.receiveShot();

        if (result == ShotResult.SUNK) {
            machine.incrementSunkShipsCount();
        }

        if (machine.getSunkShipsCount() == 10) {
            finished = true;
            winner = player;
        }

        return result;
    }


    public ShotResult playerShoot(int row, int column) throws InvalidShot {
        if (turnQueue.getCurrentPlayer() != player) {
            throw new InvalidShot("It is not your turn.");
        }

        ShotResult result = shoot(row, column);

        if (!result.allowsAnotherShot()) {
            turnQueue.nextTurn();
        }

        return result;
    }


    public ShotResult machineShoot() throws InvalidShot {
        if (finished) {
            throw new InvalidShot("The game has already finished.");
        }

        if (turnQueue.getCurrentPlayer() != machine) {
            throw new InvalidShot("It is not the machine's turn.");
        }

        ShotResult result = machine.shoot();

        if (result == ShotResult.SUNK) {
            player.incrementSunkShipsCount();
        }

        if (player.getSunkShipsCount() == 10) {
            finished = true;
            winner = machine;
        }

        if (!result.allowsAnotherShot() && !finished) {
            turnQueue.nextTurn();
        }

        return result;
    }





    // ========== About game info ==========
    public Player getPlayer() {
        return player;
    }

    public Player getCurrentPlayer() {
        return turnQueue.getCurrentPlayer();
    }

    public Machine getMachine() {
        return machine;
    }

    public boolean isFinished() {
        return finished;
    }

    public Player getWinner() {
        return winner;
    }
}