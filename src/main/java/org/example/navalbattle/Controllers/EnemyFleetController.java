package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.event.ActionEvent;

import org.example.navalbattle.Models.Board;
import org.example.navalbattle.Views.EnemyFleetView;




/**
 * Class EnemyFleetController.
 */
public class EnemyFleetController {
    @FXML private Button backButton;
    @FXML private GridPane mainGrid;

    private EnemyFleetView enemyFleetView;
    private Board board;
    private Runnable backAction;




    @FXML
    /**
     * Initializes the controller.
     */
    public void initialize() {
        backButton.setOnAction(this::goBackPosition);
    }



    /**
     * Sets enemy fleet view.
     * @param enemyFleetView the enemyFleetView value
     */
    public void setEnemyFleetView(EnemyFleetView enemyFleetView) {
        this.enemyFleetView = enemyFleetView;
    }



    /**
     * Sets board.
     * @param board the board value
     */
    public void setBoard(Board board) {
        this.board = board;
        enemyFleetView.drawBoard(board);
    }



    /**
     * Sets back action.
     * @param backAction the backAction value
     */
    public void setBackAction(Runnable backAction) {
        this.backAction = backAction;
    }



    @FXML
    /**
     * Go back position.
     * @param event the event value
     */
    private void goBackPosition(ActionEvent event) {

        if (backAction != null) {
            backAction.run();
        }
    }
}



