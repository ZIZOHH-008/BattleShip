package org.example.navalbattle;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;

/**
 * Clase NavalBattleApp.
 */
public class NavalBattleApp extends Application {

    @Override
    /**
     * Start.
     * @param stage parámetro stage
     * @throws IOException si ocurre un error durante la operación
     */
    public void start(Stage stage) throws IOException {
        WelcomeView welcomeView = new WelcomeView();
        Parent root = welcomeView.load();

        Scene scene = new Scene(root);

        stage.setTitle("Naval Battle");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}