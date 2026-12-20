package org.example.navalbattle;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;

/**
 * Class NavalBattleApp.
 */
public class NavalBattleApp extends Application {

    @Override
    /**
     * Starts the application.
     * @param stage the stage value
     * @throws IOException if an error occurs during the operation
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