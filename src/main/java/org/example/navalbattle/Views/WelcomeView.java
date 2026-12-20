package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

/**
 * Class WelcomeView.
 */
public class WelcomeView {

    /**
     * Loads the view.
     * @return operation result
     * @throws IOException if an error occurs during the operation
     */
    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/WelcomeView.fxml")
        );

        return loader.load();
    }
}