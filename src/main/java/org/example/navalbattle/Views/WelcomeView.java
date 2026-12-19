package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

import java.io.IOException;

/**
 * Clase WelcomeView.
 */
public class WelcomeView {

    /**
     * Load.
     * @return resultado de la operación
     * @throws IOException si ocurre un error durante la operación
     */
    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/WelcomeView.fxml")
        );

        return loader.load();
    }
}