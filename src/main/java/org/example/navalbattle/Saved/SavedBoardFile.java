package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Game;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;




/**
 * Clase SavedBoardFile.
 */
public class SavedBoardFile {
    private static final String DIRECTORY = "saves";
    private static final String FILE_PATH = DIRECTORY + "/saved_game.dat";
    private static final String TEMP_PATH = DIRECTORY + "/saved_game.tmp";




    /**
     * Save.
     * @param game parámetro game
     * @throws IOException si ocurre un error durante la operación
     */
    public void save(Game game) throws IOException {
        new File(DIRECTORY).mkdirs();

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(TEMP_PATH))) {
            output.writeObject(game);
        }

        Files.move(Path.of(TEMP_PATH), Path.of(FILE_PATH),
                StandardCopyOption.REPLACE_EXISTING);
    }




    /**
     * Load.
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     * @throws ClassNotFoundException si ocurre un error durante la operación
     */
    public Game load() throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(FILE_PATH))) {
            return (Game) input.readObject();
        }
    }






    /**
     * Exists.
     * @return {@code true} si se cumple la condición; {@code false} en caso contrario
     */
    public boolean exists() {
        return new File(FILE_PATH).exists();
    }





    /**
     * Delete.
     */
    public void delete() {
        new File(FILE_PATH).delete();
        new File(TEMP_PATH).delete();
    }
}