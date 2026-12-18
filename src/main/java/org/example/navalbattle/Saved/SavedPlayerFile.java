package org.example.navalbattle.Saved;

import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;
import java.io.*;




public class SavedPlayerFile {
    private static final String DIRECTORY = "saves";
    private static final String FILE_PATH = DIRECTORY + "/saved_player.txt";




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




    public boolean exists() {
        return new File(FILE_PATH).exists();
    }



    public void delete() {
        new File(FILE_PATH).delete();
    }
}