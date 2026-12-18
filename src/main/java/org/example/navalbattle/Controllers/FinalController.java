package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.IOException;





public class FinalController {
    @FXML private Button mainMenuButton;
    @FXML private Label messageLabel;
    @FXML private ImageView winnerImage;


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
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }
}
