package org.example.navalbattle.Models;

import org.example.navalbattle.Saved.SavedGame;

import java.io.IOException;




public class GameFacade {
    private static final int TOTAL_SHIPS = 10;

    private final Game game;
    private final SavedGame savedGame = new SavedGame();


    public GameFacade(Game game) {
        this.game = game;
    }



    // ========== Shots ==========
    public ShotResult playerShoot(int row, int column) throws InvalidShot, GameOver {
        return game.playerShoot(row, column);
    }


    public ShotResult machineShoot() throws InvalidShot, GameOver {
        return game.machineShoot();
    }


    public Cell getMachineLastTarget() {
        return game.getMachine().getLastTarget();
    }



    // ========== Game state ==========
    public boolean isFinished() {
        return game.isFinished();
    }


    public boolean isPlayerTurn() {
        return game.getCurrentPlayer() == game.getPlayer();
    }


    public boolean isMachineTurn() {
        return game.getCurrentPlayer() == game.getMachine();
    }


    public boolean playerWon() {
        return game.getWinner() == game.getPlayer();
    }


    public int remainingPlayerShips() {
        return TOTAL_SHIPS - game.getPlayer().getSunkShipsCount();
    }


    public int remainingMachineShips() {
        return TOTAL_SHIPS - game.getMachine().getSunkShipsCount();
    }


    public Player getPlayer() {
        return game.getPlayer();
    }


    public Machine getMachine() {
        return game.getMachine();
    }



    // ========== Save ==========
    public void save() throws IOException {
        savedGame.save(game);
    }
}