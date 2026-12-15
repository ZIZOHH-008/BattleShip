package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;



public class NavigatorController {
    public void exitToWelcome(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        Parent welcomeView = new WelcomeView().load();

        source.getScene().setRoot(welcomeView);
    }
}
