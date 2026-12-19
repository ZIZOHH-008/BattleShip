package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Game;
import java.io.IOException;





/**
 * Clase SavedGame.
 */
public class SavedGame {
    private SavedBoardFile savedBoardFile;
    private SavedPlayerFile savedPlayerFile;



    /**
     * Saved game.
     */
    public SavedGame() {
        savedBoardFile = new SavedBoardFile();
        savedPlayerFile = new SavedPlayerFile();
    }



    /**
     * Save.
     * @param game parámetro game
     * @throws IOException si ocurre un error durante la operación
     */
    public void save(Game game) throws IOException {
        if (game == null) {
            return;
        }

        if (game.isFinished()) {
            deleteSavedGame();
            return;
        }
        savedBoardFile.save(game);
        savedPlayerFile.save(game.getPlayer(), game.getMachine());
    }




    /**
     * Indica si tiene saved game.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean hasSavedGame() {
        return savedBoardFile.exists() && savedPlayerFile.exists();
    }




    /**
     * Load.
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     * @throws ClassNotFoundException si ocurre un error durante la operación
     */
    public Game load() throws IOException, ClassNotFoundException {
        if (!hasSavedGame()) {
            return null;
        }
        Game game = savedBoardFile.load();

        if (game == null || game.isFinished()) {
            deleteSavedGame();
            return null;
        }

        return game;
    }




    /**
     * Delete saved game.
     */
    public void deleteSavedGame() {
        savedBoardFile.delete();
        savedPlayerFile.delete();
    }
}
