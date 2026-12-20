package org.example.navalbattle.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.Game;
import org.example.navalbattle.Models.IAlertBox;
import org.example.navalbattle.Models.Player;
import org.example.navalbattle.Saved.SavedGame;
import org.example.navalbattle.Views.PositionView;

import java.io.IOException;




/**
 * Class WelcomeController.
 */
public class WelcomeController {
    @FXML private Button continueGameButton;
    @FXML private Button instructionsButton;
    @FXML private TextField nameCommanderField;
    @FXML private Button newGameButton;

    IAlertBox alertBox = new AlertBox();
    private final SavedGame savedGame = new SavedGame();


    @FXML
    /**
     * Initializes the controller.
     */
    public void initialize() {
        continueGameButton.setDisable(!savedGame.hasSavedGame());
    }


    @FXML
    /**
     * Starts a new game.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    void newGame(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();

        String nickname = nameCommanderField.getText().trim();
        if (nickname.isEmpty()){
            nickname = "Human";
        }
        Player player = new Player(nickname);

        source.getScene().setRoot(new PositionView(player).load());
    }



    @FXML
    /**
     * Continues a saved game.
     * @param event the event value
     * @throws IOException if an error occurs during the operation
     */
    void continueGame(ActionEvent event) throws IOException {
        try {
            Game game = savedGame.load();

            if (game == null) {
                continueGameButton.setDisable(true);
                alertBox.showInformationBox("Naval Battle", "No saved game",
                        "There is no unfinished game to continue. Start a new game.");
                return;
            }

            new NavigatorController().showGameView(event, game);

        } catch (IOException | ClassNotFoundException exception) {
            savedGame.deleteSavedGame();
            continueGameButton.setDisable(true);
            alertBox.showInformationBox("Naval Battle", "Save file error",
                    "The saved game is corrupted. Start a new game.");
        }
    }


    @FXML
    /**
     * Shows instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }
}