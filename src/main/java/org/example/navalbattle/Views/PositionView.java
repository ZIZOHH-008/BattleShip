package org.example.navalbattle.Views;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import org.example.navalbattle.Controllers.NavigatorController;
import org.example.navalbattle.Controllers.PositionController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;

import java.io.IOException;



public class PositionView {
    private GridPane positionGrid;



    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/PositionView.fxml")
        );

        Parent root = loader.load();
        PositionController controller = loader.getController();

        positionGrid = (GridPane) loader.getNamespace().get("positionGrid");
        controller.setPositionView(this);
        BoardView.createBoard(positionGrid);

        return root;
    }

}