package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Views.PositionView;

import java.io.IOException;




public class WelcomeController {
    @FXML private Button continueGameButton;
    @FXML private Button instructionsButton;
    @FXML private TextField nameCommanderField;
    @FXML private Button newGameButton;

    IAlertBox alertBox = new AlertBox();


    @FXML
    void newGame(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        String nickname = nameCommanderField.getText().trim();
        if (nickname.isEmpty()){
            nickname = "Human";
        }
        Player player = new Player(nickname);

        source.getScene().setRoot(new PositionView(player).load());
    }



    @FXML
    void continueGame(){

    }


    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }
}
