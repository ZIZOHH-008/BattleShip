package org.example.navalbattle.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;

import java.io.IOException;



public class GameView {
    private GridPane mainGrid;
    private GridPane positionGrid;



    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/GameView.fxml")
        );

        Parent root = loader.load();

        mainGrid = (GridPane) loader.getNamespace().get("mainGrid");
        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");

        BoardView.createBoard(mainGrid);
        BoardView.createBoard(positionGrid);

        return root;
    }
}