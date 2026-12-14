package org.example.navalbattle.Views;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.navalbattle.Models.AlertBox;
import org.example.navalbattle.Models.IAlertBox;

import java.io.IOException;



public class FinalView {
    public Parent load() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/navalbattle/FinalView.fxml")
        );

        return loader.load();
    }

}