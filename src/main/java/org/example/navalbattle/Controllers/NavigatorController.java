package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import org.example.navalbattle.Models.Game;
import org.example.navalbattle.Models.Machine;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Views.FinalView;
import org.example.navalbattle.Views.GameView;
import org.example.navalbattle.Views.WelcomeView;

import java.io.IOException;




public class NavigatorController {

    public void exitToWelcome(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        Parent root = new WelcomeView().load();
        source.getScene().setRoot(root);
    }


    public void showGameView(ActionEvent event, Game game) throws IOException {
        Node source = (Node) event.getSource();

        GameView gameView = new GameView();
        Parent root = gameView.load();

        gameView.setGame(game);

        source.getScene().setRoot(root);
    }


    public void showFinalView(Node source, Game game, Player player) throws IOException {
        boolean playerWon = game.getWinner() == player;

        Parent root = new FinalView().load(playerWon);
        source.getScene().setRoot(root);
    }
}

