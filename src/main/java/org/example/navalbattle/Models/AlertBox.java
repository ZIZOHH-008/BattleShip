package org.example.navalbattle.Models;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import org.example.navalbattle.Models.IAlertBox;

import java.util.Optional;



public class AlertBox implements IAlertBox {
    @Override
    public void showInformationBox(String title, String header, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);

        alert.showAndWait();
    }


    @Override
    public void showInstructions() {
        showInformationBox(
                "Cincuentazo",
                "Game Instructions",
                "1. On each turn, you must play a card without making the table sum exceed 50.\n\n" +
                        "2. Cards from 2 to 8 and 10 add their face value.\n" +
                        "3. The 9 neither adds nor subtracts.\n" +
                        "4. J, Q, and K cards subtract 10.\n" +
                        "5. The Ace (A) adds 1 or 10, whichever is more convenient.\n\n" +
                        "6. After playing a card, you must draw another card from the deck to keep 4 cards in your hand."
        );
    }
}