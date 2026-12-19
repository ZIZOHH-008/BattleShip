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
 * Clase GameController.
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
     * Establece view.
     * @param view parámetro view
     */
    public void setView(GameView view) {
        this.view = view;
    }


    /**
     * Establece player.
     * @param player parámetro player
     */
    public void setPlayer(Player player) {
        this.player = player;

        view.drawPlayerFleet(player);
    }



    /**
     * Establece game.
     * @param game parámetro game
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
     * Prepare machine turn.
     */
    private void prepareMachineTurn() {
        machineTurnThread = new TurnThread(
                Duration.seconds(0.7),
                this::executeMachineShot
        );

        gameResultShown = false;
    }




    /**
     * Draw boards.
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
     * Refresh game info.
     */
    private void refreshGameInfo() {
        updateRemainingShips();
        updateTurnLabel();
    }






    // ========== Player actions ==========
    /**
     * Handle shot.
     * @param row parámetro row
     * @param column parámetro column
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
     * Update remaining ships.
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
     * Update turn label.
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
     * Schedule final view.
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
     * Play machine turn.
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
     * Execute machine shot.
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
     * Show machine shot.
     * @param result parámetro result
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
     * Save progress.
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
     * Instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }



    @FXML
    /**
     * Exit game.
     * @param event parámetro event
     * @throws IOException si ocurre un error durante la operación
     */
    void exitGame(ActionEvent event) throws IOException {
        if (machineTurnThread != null) {
            machineTurnThread.interrupt();
        }
        new NavigatorController().exitToWelcome(event);
    }



    /**
     * Show final view.
     * @throws IOException si ocurre un error durante la operación
     */
    private void showFinalView() throws IOException {
        new NavigatorController().showFinalView(
                view.getTurnLabel(),
                facade.playerWon()
        );
    }
}
