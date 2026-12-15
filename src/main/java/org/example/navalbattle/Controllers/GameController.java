package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Views.FinalView;

import java.io.IOException;




public class GameController {
    @FXML private TextArea actionsField;
    @FXML private Button exitButton;
    @FXML private Button helpButtom;
    @FXML private GridPane mainGrid;
    @FXML private GridPane positionGrid;
    @FXML private Label remainingBotLabel;
    @FXML private Label remainingPlayerLabel;
    @FXML private Label turnLabel;


    IAlertBox alertBox = new AlertBox();




    public void showFinalView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new FinalView().load());
    }




    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }


    @FXML
    void exitGame(ActionEvent event) throws IOException {
        new NavigatorController().exitToWelcome(event);
    }
}