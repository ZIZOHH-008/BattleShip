package org.example.navalbattle.Views;

import org.example.navalbattle.Controllers.PositionController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Models.Player;

import java.io.IOException;



public class PositionView {
    private GridPane positionGrid;
    private Player player;
    private Board board;


    public void setPlayer(Player player) {
        this.player = player;
        this.board = player.getPositionBoard();
    }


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