package org.example.navalbattle.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import org.example.navalbattle.Models.*;
import org.example.navalbattle.Threads.TurnThread;
import org.example.navalbattle.Views.GameView;

import java.io.IOException;



/**
 * Class GameController.
 */
public class GameController {
    @FXML private Button exitButton;
    @FXML private Button helpButtom;

    private GameView view;
    private TurnThread machineTurnThread;
    private final IAlertBox alertBox = new AlertBox();
    private boolean gameResultShown;
    private Player player;
    private GameFacade facade;


    /**
     * Sets view.
     * @param view the view value
     */
    public void setView(GameView view) {
        this.view = view;
    }


    /**
     * Sets player.
     * @param player the player value
     */
    public void setPlayer(Player player) {
        this.player = player;

        view.drawPlayerFleet(player);
    }



    /**
     * Sets game.
     * @param game the game value
     */
    public void setGame(Game game) {
        this.facade = new GameFacade(game);
        this.player = facade.getPlayer();

        prepareMachineTurn();

        drawBoards();
        refreshGameInfo();

        saveProgress();
        playMachineTurn();
    }





    /**
     * Prepares the machine turn.
     */
    private void prepareMachineTurn() {
        machineTurnThread = new TurnThread(
                Duration.seconds(0.7),
                this::executeMachineShot
        );

        gameResultShown = false;
    }




    /**
     * Draws the boards.
     */
    private void drawBoards() {
        view.drawPlayerFleet(player);
        view.restoreBoards(
                player.getPositionBoard(),
                facade.getMachine().getPositionBoard(),
                player,
                facade.getMachine()
        );
        view.configureMainBoardClicks(this::handleShot);
    }



    /**
     * Refreshes game info.
     */
    private void refreshGameInfo() {
        updateRemainingShips();
        updateTurnLabel();
    }






    // ========== Player actions ==========
    /**
     * Handles a shot.
     * @param row the row value
     * @param column the column value
     */
    private void handleShot(int row, int column) {
        try {
            ShotResult result = facade.playerShoot(row, column);
            saveProgress();
            view.showShotResult(row, column, result, true);
            refreshGameInfo();

            if (result == ShotResult.SUNK) {
                view.updateSunkShip(facade.getMachine(), true);
            }
            playMachineTurn();

        } catch (InvalidShot | GameOver exception) {
            view.showMessage(exception.getMessage());
        }
    }





    // ========== Information ==========
    /**
     * Updates the remaining ships count.
     */
    private void updateRemainingShips() {
        if (facade == null) {
            return;
        }

        view.updateRemainingShips(
                facade.remainingMachineShips(),
                facade.remainingPlayerShips()
        );
    }



    /**
     * Updates the turn label.
     */
    private void updateTurnLabel() {
        if (facade.isFinished()) {
            view.updateTurnLabel("End");
            scheduleFinalView();
            view.updateBoardInteraction(false);
            return;
        }

        if (facade.isPlayerTurn()) {
            view.updateTurnLabel(player.getNickname());

        } else {
            view.updateTurnLabel("Bot");
        }
        view.updateBoardInteraction(facade.isPlayerTurn());
    }



    /**
     * Schedules the final view.
     */
    private void scheduleFinalView() {
        if (gameResultShown) {
            return;
        }
        gameResultShown = true;

        TurnThread delay = new TurnThread(
                Duration.seconds(3),
                () -> {
                    try {
                        showFinalView();

                    } catch (IOException exception) {
                        exception.printStackTrace();
                    }
                }
        );
        delay.start();
    }





    // ========== Machine turn ==========
    /**
     * Plays the machine turn.
     */
    private void playMachineTurn() {
        if (facade.isFinished() || !facade.isMachineTurn()) {
            updateTurnLabel();
            return;
        }
        updateTurnLabel();
        machineTurnThread.interrupt();
        machineTurnThread = new TurnThread(
                Duration.seconds(0.7),
                this::executeMachineShot
        );
        machineTurnThread.start();
    }



    /**
     * Executes the machine shot.
     */
    private void executeMachineShot() {
        if (facade.isFinished() || !facade.isMachineTurn()) {
            updateTurnLabel();
            return;
        }
        try {
            ShotResult result = facade.machineShoot();
            saveProgress();
            showMachineShot(result);
            refreshGameInfo();
            playMachineTurn();

        } catch (InvalidShot | GameOver exception) {
            view.showMessage(exception.getMessage());
            updateTurnLabel();
        }
    }



    /**
     * Shows the machine shot result.
     * @param result the result value
     */
    private void showMachineShot(ShotResult result) {
        Cell target = facade.getMachineLastTarget();
        if (result == ShotResult.SUNK) {
            view.updateSunkShip(player, false);
        }
        view.showShotResult(
                target.getRow(),
                target.getColumn(),
                result,
                false
        );
    }






    // ========== Save game ==========
    /**
     * Saves game progress.
     */
    private void saveProgress() {
        try {
            facade.save();
        } catch (IOException exception) {
            view.showMessage("Error saving game: " + exception.getMessage());
        }
    }






    // ========== idk ==========
    @FXML
    /**
     * Shows instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }



    @FXML
    /**
     * Exits the game.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    void exitGame(ActionEvent event) throws IOException {
        if (machineTurnThread != null) {
            machineTurnThread.interrupt();
        }
        new NavigatorController().exitToWelcome(event);
    }



    /**
     * Shows the final view.
     * @throws IOException if an error occurs during the operation
     */
    private void showFinalView() throws IOException {
        new NavigatorController().showFinalView(
                view.getTurnLabel(),
                facade.playerWon()
        );
    }
}
