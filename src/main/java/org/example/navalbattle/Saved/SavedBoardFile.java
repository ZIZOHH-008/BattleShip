package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Game;
import java.io.*;




public class SavedBoardFile {
    private static final String DIRECTORY = "saves";
    private static final String FILE_PATH = DIRECTORY + "/saved_game.dat";




    public void save(Game game) throws IOException {
        File directory = new File(DIRECTORY);
        directory.mkdirs();

        ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_PATH)
        );

        output.writeObject(game);
        output.close();
    }




    public Game load() throws IOException, ClassNotFoundException {
        ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(FILE_PATH)
        );

        Game game = (Game) input.readObject();
        input.close();

        return game;
    }






    public boolean exists() {
        return new File(FILE_PATH).exists();
    }





    public void delete() {
        new File(FILE_PATH).delete();
    }
}
