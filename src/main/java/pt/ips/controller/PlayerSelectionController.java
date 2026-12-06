package pt.ips.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import pt.ips.App;
import pt.ips.model.Player;

import java.io.IOException;

/**
 * Controls player identification and readiness.
 */
public class PlayerSelectionController {

    @FXML private TextField playerOneField;
    @FXML private TextField playerTwoField;

    @FXML private Button playerOneButton;

    /** Confirms a name or makes it editable again when the player cancels. */
    @FXML
    private void onReady(ActionEvent event) throws IOException {
        Button button = (Button) event.getSource();
        boolean first = button == playerOneButton;
        TextField field = first ? playerOneField : playerTwoField;
        TextField other = first ? playerTwoField : playerOneField;
        String player = first ? "Jogador 1" : "Jogador 2";

        if (!field.isEditable()) {
            field.setEditable(true);
            button.getStyleClass().remove("cancel");
            button.setAccessibleText(player + " pronto");
            field.requestFocus();
            return;
        }

        String name = field.getText().trim();
        if (!Player.isValidName(name)) {
            showError("O " + player + " deve introduzir um nome válido.");
            return;
        }
        if (!other.isEditable() && name.equalsIgnoreCase(other.getText())) {
            showError("Os nomes devem ser diferentes.");
            return;
        }

        field.setText(name);
        field.setEditable(false);
        button.getStyleClass().add("cancel");
        button.setAccessibleText("Cancelar " + player);

        if (!other.isEditable()) {
            App.setPlayerNames(playerOneField.getText(), playerTwoField.getText());
            App.setRoot("game");
        }
    }

    /**
     * Displays a validation error.
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING, message);
        alert.setTitle("Aviso");
        alert.setHeaderText("Aviso");
        alert.showAndWait();
    }

    /**
     * Returns to difficulty selection when Escape is pressed.
     *
     * @param event Keyboard event.
     * @throws IOException If the view cannot be loaded.
     */
    @FXML
    private void onKeyPressed(KeyEvent event) throws IOException {
        if (event.getCode() == KeyCode.ESCAPE) {
            event.consume();
            App.setRoot("difficulty");
        }
    }
}