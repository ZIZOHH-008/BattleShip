package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

public class GameView {

    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/GameView.fxml")
        );

        return loader.load();
    }
}