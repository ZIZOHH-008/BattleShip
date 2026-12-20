package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Game;
import java.io.IOException;





/**
 * Class SavedGame.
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
     * @param game the game value
     * @throws IOException if an error occurs during the operation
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
     * Checks whether it has saved game.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean hasSavedGame() {
        return savedBoardFile.exists() && savedPlayerFile.exists();
    }




    /**
     * Loads the view.
     * @return operation result
     * @throws IOException if an error occurs during the operation
     * @throws ClassNotFoundException if an error occurs during the operation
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
