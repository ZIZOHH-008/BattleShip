package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;

import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Views.EnemyFleetView;




/**
 * Clase EnemyFleetController.
 */
public class EnemyFleetController {
    @FXML private Button backButton;
    @FXML private GridPane mainGrid;

    private EnemyFleetView enemyFleetView;
    private Board board;
    private Runnable backAction;




    @FXML
    /**
     * Initialize.
     */
    public void initialize() {
        backButton.setOnAction(this::goBackPosition);
    }



    /**
     * Establece enemy fleet view.
     * @param enemyFleetView parámetro enemyFleetView
     */
    public void setEnemyFleetView(EnemyFleetView enemyFleetView) {
        this.enemyFleetView = enemyFleetView;
    }



    /**
     * Establece board.
     * @param board parámetro board
     */
    public void setBoard(Board board) {
        this.board = board;
        enemyFleetView.drawBoard(board);
    }



    /**
     * Establece back action.
     * @param backAction parámetro backAction
     */
    public void setBackAction(Runnable backAction) {
        this.backAction = backAction;
    }



    @FXML
    /**
     * Go back position.
     * @param event parámetro event
     */
    private void goBackPosition(ActionEvent event) {

        if (backAction != null) {
            backAction.run();
        }
    }
}



