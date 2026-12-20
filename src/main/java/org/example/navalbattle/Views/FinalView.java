package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.navalbattle.Controllers.FinalController;

import java.io.IOException;




/**
 * Class FinalView.
 */
public class FinalView {

    /**
     * Loads the view.
     * @param playerWon the playerWon value
     * @return operation result
     * @throws IOException if an error occurs during the operation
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