package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.IOException;





/**
 * Clase FinalController.
 */
public class FinalController {
    @FXML private Button mainMenuButton;
    @FXML private Label messageLabel;
    @FXML private ImageView winnerImage;


    /**
     * Establece winner.
     * @param playerWon parámetro playerWon
     */
    public void setWinner(boolean playerWon) {
        if (playerWon) {
            messageLabel.setText("You won!");
            winnerImage.setImage(
                    new Image(getClass().getResourceAsStream("/Images/winner.jpeg"))
            );

        } else {
            messageLabel.setText("You lost!");
            winnerImage.setImage(
                    new Image(getClass().getResourceAsStream("/Images/losser.jpg"))
            );
        }
    }



    @FXML
    /**
     * Exit game.
     * @param event parámetro event
     * @throws IOException si ocurre un error durante la operación
     */
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }
}
