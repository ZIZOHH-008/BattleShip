package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import org.example.navalbattle.Models.Game;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Views.FinalView;
import org.example.navalbattle.Views.GameView;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;




/**
 * Class NavigatorController.
 */
public class NavigatorController {

    /**
     * Returns to the welcome view.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    public void exitToWelcome(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        Parent root = new WelcomeView().load();
        source.getScene().setRoot(root);
    }


    /**
     * Shows the game view.
     * @param event the event value
     * @param game the game value
     * @throws IOException if an error occurs during the operation
     */
    public void showGameView(ActionEvent event, Game game) throws IOException {
        Node source = (Node) event.getSource();

        GameView gameView = new GameView();
        Parent root = gameView.load();

        gameView.setGame(game);

        source.getScene().setRoot(root);
    }


    /**
     * Shows the final view.
     * @param source the source value
     * @param playerWon the playerWon value
     * @throws IOException if an error occurs during the operation
     */
    public void showFinalView(Node source, boolean playerWon) throws IOException {
        Parent root = new FinalView().load(playerWon);
        source.getScene().setRoot(root);
    }
}

