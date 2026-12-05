package pt.ips.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import pt.ips.App;

import java.io.IOException;

/**
 * Controls player identification and readiness.
 */
public class PlayerSelectionController {

    @FXML private TextField playerOneField;
    @FXML private TextField playerTwoField;

    @FXML private Button playerOneButton;
    @FXML private Button playerTwoButton;

    private boolean playerOneReady = false;
    private boolean playerTwoReady = false;

    /**
     * Confirms or cancels the first player's readiness.
     */
    @FXML
    private void onPlayerOneReady() throws IOException {

        if (playerOneReady) {
            playerOneReady = false;
            playerOneField.setEditable(true);

            playerOneButton.getStyleClass().remove("cancel-blue");
            playerOneButton.setAccessibleText("Jogador 1 pronto");

            App.setPlayerNames(null, null);

            playerOneField.requestFocus();
            checkPlayers();

            return;
        }

        String name = playerOneField.getText().trim();

        if (!validName(name)) {
            showError("O Jogador 1 deve introduzir um nome válido.");
            return;
        }

        if (playerTwoReady &&
                name.equalsIgnoreCase(playerTwoField.getText().trim())) {
            showError("Os nomes devem ser diferentes.");
            return;
        }

        playerOneField.setText(name);
        playerOneReady = true;
        playerOneField.setEditable(false);

        playerOneButton.getStyleClass().add("cancel-blue");
        playerOneButton.setAccessibleText("Cancelar Jogador 1");

        checkPlayers();
    }

    /**
     * Confirms or cancels the second player's readiness.
     */
    @FXML
    private void onPlayerTwoReady() throws IOException {

        if (playerTwoReady) {
            playerTwoReady = false;
            playerTwoField.setEditable(true);

            playerTwoButton.getStyleClass().remove("cancel-red");
            playerTwoButton.setAccessibleText("Jogador 2 pronto");

            App.setPlayerNames(null, null);

            playerTwoField.requestFocus();
            checkPlayers();

            return;
        }

        String name = playerTwoField.getText().trim();

        if (!validName(name)) {
            showError("O Jogador 2 deve introduzir um nome válido.");
            return;
        }

        if (playerOneReady &&
                name.equalsIgnoreCase(playerOneField.getText().trim())) {
            showError("Os nomes devem ser diferentes.");
            return;
        }

        playerTwoField.setText(name);
        playerTwoReady = true;
        playerTwoField.setEditable(false);

        playerTwoButton.getStyleClass().add("cancel-red");
        playerTwoButton.setAccessibleText("Cancelar Jogador 2");

        checkPlayers();
    }

    /**
     * Starts the match when both players are ready.
     *
     * @throws IOException If the game view cannot be loaded.
     */
    private void checkPlayers() throws IOException {
        if (playerOneReady && playerTwoReady) {
            App.setPlayerNames(
                    playerOneField.getText(),
                    playerTwoField.getText()
            );

            App.setRoot("game");
        }
    }

    /**
     * Validates a name for the game and score file.
     */
    private boolean validName(String name) {
        return !name.isBlank() && !name.contains(";") &&
                !name.contains("\n") && !name.contains("\r");
    }

    /**
     * Displays a validation error.
     */
    private void showError(String message) {
        new Alert(Alert.AlertType.WARNING, message).showAndWait();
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