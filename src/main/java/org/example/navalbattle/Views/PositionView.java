package org.example.navalbattle.Views;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.example.navalbattle.Controllers.NavigatorController;
import org.example.navalbattle.Controllers.PositionController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.Player;

import java.io.IOException;



public class PositionView {
    private GridPane positionGrid;
    private Player player;


    public PositionView(Player player) {
        this.player = player;
    }



    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/PositionView.fxml")
        );

        Parent root = loader.load();
        PositionController controller = loader.getController();

        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");

        controller.setPositionView(this);
        controller.setPlayer(player);
        BoardView.createBoard(positionGrid);

        return root;
    }

}