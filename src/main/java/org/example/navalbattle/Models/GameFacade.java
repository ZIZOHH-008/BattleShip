package org.example.navalbattle.Models;

import org.example.navalbattle.Saved.SavedGame;

import java.io.IOException;




/**
 * Class GameFacade.
 */
public class GameFacade {
    private static final int TOTAL_SHIPS = 10;

    private final Game game;
    private final SavedGame savedGame = new SavedGame();


    /**
     * Game facade.
     * @param game the game value
     */
    public GameFacade(Game game) {
        this.game = game;
    }



    // ========== Shots ==========
    /**
     * Processes a player shot.
     * @param row the row value
     * @param column the column value
     * @return operation result
     * @throws InvalidShot if an error occurs during the operation
     * @throws GameOver if an error occurs during the operation
     */
    public ShotResult playerShoot(int row, int column) throws InvalidShot, GameOver {
        return game.playerShoot(row, column);
    }


    /**
     * Processes a machine shot.
     * @return operation result
     * @throws InvalidShot if an error occurs during the operation
     * @throws GameOver if an error occurs during the operation
     */
    public ShotResult machineShoot() throws InvalidShot, GameOver {
        return game.machineShoot();
    }


    /**
     * Gets machine last target.
     * @return operation result
     */
    public Cell getMachineLastTarget() {
        return game.getMachine().getLastTarget();
    }



    // ========== Game state ==========
    /**
     * Checks whether finished.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isFinished() {
        return game.isFinished();
    }


    /**
     * Checks whether player turn.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isPlayerTurn() {
        return game.getCurrentPlayer() == game.getPlayer();
    }


    /**
     * Checks whether machine turn.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean isMachineTurn() {
        return game.getCurrentPlayer() == game.getMachine();
    }


    /**
     * Player won.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean playerWon() {
        return game.getWinner() == game.getPlayer();
    }


    /**
     * Remaining player ships.
     * @return resulting numeric value
     */
    public int remainingPlayerShips() {
        return TOTAL_SHIPS - game.getPlayer().getSunkShipsCount();
    }


    /**
     * Remaining machine ships.
     * @return resulting numeric value
     */
    public int remainingMachineShips() {
        return TOTAL_SHIPS - game.getMachine().getSunkShipsCount();
    }


    /**
     * Gets player.
     * @return operation result
     */
    public Player getPlayer() {
        return game.getPlayer();
    }


    /**
     * Gets machine.
     * @return operation result
     */
    public Machine getMachine() {
        return game.getMachine();
    }



    // ========== Save ==========
    /**
     * Save.
     * @throws IOException if an error occurs during the operation
     */
    public void save() throws IOException {
        savedGame.save(game);
    }
}