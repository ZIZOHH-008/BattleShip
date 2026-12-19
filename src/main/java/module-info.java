/**
 * Módulo principal de NavalBattle.
 */
module org.example.navalbattle {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.navalbattle to javafx.fxml;
    opens org.example.navalbattle.Controllers to javafx.fxml;
    opens org.example.navalbattle.Views to javafx.fxml;

    exports org.example.navalbattle;
}