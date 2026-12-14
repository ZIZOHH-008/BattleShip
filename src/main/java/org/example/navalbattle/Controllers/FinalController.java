package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;

public class FinalController {

    public void showWelcomeView(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        source.getScene().setRoot(new WelcomeView().load());
    }
}