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
 * Clase WelcomeController.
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
     * Initialize.
     */
    public void initialize() {
        continueGameButton.setDisable(!savedGame.hasSavedGame());
    }


    @FXML
    /**
     * New game.
     * @param event parámetro event
     * @throws IOException si ocurre un error durante la operación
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
     * Continue game.
     * @param event parámetro event
     * @throws IOException si ocurre un error durante la operación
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
     * Instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }
}