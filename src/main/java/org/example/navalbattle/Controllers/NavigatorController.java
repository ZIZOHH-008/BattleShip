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
 * Clase NavigatorController.
 */
public class NavigatorController {

    /**
     * Exit to welcome.
     * @param event parámetro event
     * @throws IOException si ocurre un error durante la operación
     */
    public void exitToWelcome(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        Parent root = new WelcomeView().load();
        source.getScene().setRoot(root);
    }


    /**
     * Show game view.
     * @param event parámetro event
     * @param game parámetro game
     * @throws IOException si ocurre un error durante la operación
     */
    public void showGameView(ActionEvent event, Game game) throws IOException {
        Node source = (Node) event.getSource();

        GameView gameView = new GameView();
        Parent root = gameView.load();

        gameView.setGame(game);

        source.getScene().setRoot(root);
    }


    /**
     * Show final view.
     * @param source parámetro source
     * @param playerWon parámetro playerWon
     * @throws IOException si ocurre un error durante la operación
     */
    public void showFinalView(Node source, boolean playerWon) throws IOException {
        Parent root = new FinalView().load(playerWon);
        source.getScene().setRoot(root);
    }
}

