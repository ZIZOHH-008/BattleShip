package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Game;
import java.io.IOException;





public class SavedGame {
    private SavedBoardFile savedBoardFile;
    private SavedPlayerFile savedPlayerFile;



    public SavedGame() {
        savedBoardFile = new SavedBoardFile();
        savedPlayerFile = new SavedPlayerFile();
    }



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




    public boolean hasSavedGame() {
        return savedBoardFile.exists() && savedPlayerFile.exists();
    }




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




    public void deleteSavedGame() {
        savedBoardFile.delete();
        savedPlayerFile.delete();
    }
}
