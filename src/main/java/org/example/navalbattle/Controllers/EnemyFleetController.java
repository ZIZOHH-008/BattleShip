package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;

import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Views.EnemyFleetView;




public class EnemyFleetController {
    @FXML private Button backButton;
    @FXML private GridPane mainGrid;

    private EnemyFleetView enemyFleetView;
    private Board board;
    private Runnable backAction;




    @FXML
    public void initialize() {
        backButton.setOnAction(this::goBackPosition);
    }



    public void setEnemyFleetView(EnemyFleetView enemyFleetView) {
        this.enemyFleetView = enemyFleetView;
    }



    public void setBoard(Board board) {
        this.board = board;
        enemyFleetView.drawBoard(board);
    }



    public void setBackAction(Runnable backAction) {
        this.backAction = backAction;
    }



    @FXML
    private void goBackPosition(ActionEvent event) {

        if (backAction != null) {
            backAction.run();
        }
    }
}



