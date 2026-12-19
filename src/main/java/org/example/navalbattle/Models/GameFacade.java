package org.example.navalbattle.Models;

import org.example.navalbattle.Saved.SavedGame;

import java.io.IOException;




/**
 * Clase GameFacade.
 */
public class GameFacade {
    private static final int TOTAL_SHIPS = 10;

    private final Game game;
    private final SavedGame savedGame = new SavedGame();


    /**
     * Game facade.
     * @param game parámetro game
     */
    public GameFacade(Game game) {
        this.game = game;
    }



    // ========== Shots ==========
    /**
     * Player shoot.
     * @param row parámetro row
     * @param column parámetro column
     * @return resultado de la operación
     * @throws InvalidShot si ocurre un error durante la operación
     * @throws GameOver si ocurre un error durante la operación
     */
    public ShotResult playerShoot(int row, int column) throws InvalidShot, GameOver {
        return game.playerShoot(row, column);
    }


    /**
     * Machine shoot.
     * @return resultado de la operación
     * @throws InvalidShot si ocurre un error durante la operación
     * @throws GameOver si ocurre un error durante la operación
     */
    public ShotResult machineShoot() throws InvalidShot, GameOver {
        return game.machineShoot();
    }


    /**
     * Obtiene machine last target.
     * @return resultado de la operación
     */
    public Cell getMachineLastTarget() {
        return game.getMachine().getLastTarget();
    }



    // ========== Game state ==========
    /**
     * Indica si finished.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isFinished() {
        return game.isFinished();
    }


    /**
     * Indica si player turn.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isPlayerTurn() {
        return game.getCurrentPlayer() == game.getPlayer();
    }


    /**
     * Indica si machine turn.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean isMachineTurn() {
        return game.getCurrentPlayer() == game.getMachine();
    }


    /**
     * Player won.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean playerWon() {
        return game.getWinner() == game.getPlayer();
    }


    /**
     * Remaining player ships.
     * @return valor numérico resultante
     */
    public int remainingPlayerShips() {
        return TOTAL_SHIPS - game.getPlayer().getSunkShipsCount();
    }


    /**
     * Remaining machine ships.
     * @return valor numérico resultante
     */
    public int remainingMachineShips() {
        return TOTAL_SHIPS - game.getMachine().getSunkShipsCount();
    }


    /**
     * Obtiene player.
     * @return resultado de la operación
     */
    public Player getPlayer() {
        return game.getPlayer();
    }


    /**
     * Obtiene machine.
     * @return resultado de la operación
     */
    public Machine getMachine() {
        return game.getMachine();
    }



    // ========== Save ==========
    /**
     * Save.
     * @throws IOException si ocurre un error durante la operación
     */
    public void save() throws IOException {
        savedGame.save(game);
    }
}