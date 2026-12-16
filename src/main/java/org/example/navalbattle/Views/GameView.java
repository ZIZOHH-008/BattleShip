package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Controllers.GameController;
import org.example.navalbattle.Models.Game;
import org.example.navalbattle.Models.Player;

import java.io.IOException;



public class GameView {
    private GridPane mainGrid;
    private GridPane positionGrid;
    private GameController gameController;


    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/GameView.fxml")
        );

        Parent root = loader.load();

        mainGrid = (GridPane) loader.getNamespace().get("mainGrid");
        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");
        gameController = loader.getController();

        BoardView.createBoard(mainGrid);
        BoardView.createBoard(positionGrid);

        return root;
    }


    public void setPlayer(Player player) {
        gameController.setPlayer(player);
    }


    public void setGame(Game game) {
        gameController.setGame(game);
    }
}