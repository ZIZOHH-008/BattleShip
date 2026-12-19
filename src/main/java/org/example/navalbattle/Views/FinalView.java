package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.navalbattle.Controllers.FinalController;

import java.io.IOException;




/**
 * Clase FinalView.
 */
public class FinalView {

    /**
     * Load.
     * @param playerWon parámetro playerWon
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     */
    public Parent load(boolean playerWon) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/org/example/navalbattle/FinalView.fxml"
                )
        );

        Parent root = loader.load();

        FinalController controller = loader.getController();
        controller.setWinner(playerWon);

        return root;
    }
}