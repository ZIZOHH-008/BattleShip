package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Views.PositionView;

import java.io.IOException;




public class WelcomeController {
    @FXML private Button continueGameButton;
    @FXML private Button instructionsButton;
    @FXML private TextField nameCommanderField;
    @FXML private Button newGameButton;

    IAlertBox alertBox = new AlertBox();



    public void showPositionView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new PositionView().load());
    }



    @FXML
    void initialize() {}


    @FXML
    void newGame(){

    }


    @FXML
    void continueGame(){

    }


    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


}
