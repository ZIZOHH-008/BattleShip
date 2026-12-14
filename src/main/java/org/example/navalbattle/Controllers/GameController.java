package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Views.FinalView;

import java.io.IOException;

public class GameController {
    IAlertBox alertBox = new AlertBox();

    
    public void showFinalView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new FinalView().load());
    }


    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }
}