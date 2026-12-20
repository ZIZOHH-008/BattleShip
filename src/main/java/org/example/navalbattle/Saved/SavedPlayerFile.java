package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;
import java.io.*;




/**
 * Class SavedPlayerFile.
 */
public class SavedPlayerFile {
    private static final String DIRECTORY = "saves";
    private static final String FILE_PATH = DIRECTORY + "/saved_player.txt";




    /**
     * Save.
     * @param player the player value
     * @param machine the machine value
     * @throws IOException if an error occurs during the operation
     */
    public void save(Player player, Machine machine) throws IOException {
        File directory = new File(DIRECTORY);
        directory.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_PATH))) {

            writer.write(player.getNickname());
            writer.newLine();

            writer.write(String.valueOf(machine.getSunkShipsCount()));
            writer.newLine();

            writer.write(String.valueOf(player.getSunkShipsCount()));
        }
    }




    /**
     * Exists.
     * @return {@code true} if the condition is met; {@code false} otherwise
     */
    public boolean exists() {
        return new File(FILE_PATH).exists();
    }



    /**
     * Delete.
     */
    public void delete() {
        new File(FILE_PATH).delete();
    }
}