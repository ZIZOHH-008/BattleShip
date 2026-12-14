package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import org.example.navalbattle.Views.GameView;

import java.io.IOException;



public class PositionController {

    public void showGameView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new GameView().load());
    }
}