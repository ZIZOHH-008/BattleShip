
package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Views.GameView;
import org.example.navalbattle.Views.PositionView;

import javafx.event.ActionEvent;
import javafx.scene.Node;

import java.io.IOException;




public class PositionController {
    private PositionView positionView;
    @FXML private Label AmountFrigateLabel;
    @FXML private Label amountAircraftLabel;
    @FXML private Label amountDestroyerLabel;
    @FXML private Label amountSubmarineLabel;

    @FXML private Button continueBattleButton;
    @FXML private Button exitButton;
    @FXML private Button helpButtom;

    @FXML private GridPane positionGrid;
    @FXML private TextArea positionsArea;

    IAlertBox alertBox = new AlertBox();



    @FXML
    public void setPositionView(PositionView positionView) {
        this.positionView = positionView;
    }



    public void showGameView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new GameView().load());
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
