package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Clase WelcomeController.
 */
public class WelcomeController {
    @FXML
    private Label welcomeText;

    @FXML
    /**
     * On hello button click.
     */
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
