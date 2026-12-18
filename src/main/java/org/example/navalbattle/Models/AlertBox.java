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
                "Naval Battle",
                "Game Instructions",
                "1. Drag each ship onto the position board. Press R while dragging to rotate it.\n" +
                        "2. Ships cannot overlap or leave the board. Place all 10 ships to continue.\n" +
                        "3. Before starting you can use the enemy fleet button to check the machine's board.\n\n" +
                        "4. Click a cell on the main board to shoot. X is water, / is hit and S is sunk.\n" +
                        "5. Water passes the turn to the machine. Hit or sunk lets you shoot again.\n" +
                        "6. The first player to sink all 10 enemy ships wins.\n\n" +
                        "7. The game saves automatically after every shot. Use Continue game to resume."
        );
    }
}