package pt.ips.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import pt.ips.App;

import java.io.IOException;

/**
 * Controls player identification and readiness.
 */
public class PlayerSelectionController {

    @FXML
    private TextField playerOneField;

    @FXML
    private TextField playerTwoField;

    @FXML
    private Button playerOneButton;

    @FXML
    private Button playerTwoButton;

    @FXML
    private Label statusLabel;

    private boolean playerOneReady = false;
    private boolean playerTwoReady = false;

    /**
     * Confirms or cancels the first player's readiness.
     */
    @FXML
    private void onPlayerOneReady() {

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

        if (name.isEmpty()) {
            statusLabel.setText(
                    "O Jogador 1 deve introduzir um nome.");
            return;
        }

        if (playerTwoReady &&
                name.equalsIgnoreCase(
                        playerTwoField.getText().trim())) {

            statusLabel.setText("Os nomes devem ser diferentes.");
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
    private void onPlayerTwoReady() {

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

        if (name.isEmpty()) {
            statusLabel.setText(
                    "O Jogador 2 deve introduzir um nome.");
            return;
        }

        if (playerOneReady &&
                name.equalsIgnoreCase(
                        playerOneField.getText().trim())) {

            statusLabel.setText("Os nomes devem ser diferentes.");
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
     * Checks the readiness of both players.
     */
    private void checkPlayers() {

        if (playerOneReady && playerTwoReady) {

            App.setPlayerNames(
                    playerOneField.getText(),
                    playerTwoField.getText()
            );

            statusLabel.setText(
                    "Ambos os jogadores estão prontos!");

            System.out.println(
                    "Player 1: " + App.getPlayerOneName());

            System.out.println(
                    "Player 2: " + App.getPlayerTwoName());

            System.out.println("Both players are ready!");

        } else if (playerOneReady) {

            statusLabel.setText("À espera do Jogador 2...");

        } else if (playerTwoReady) {

            statusLabel.setText("À espera do Jogador 1...");

        } else {

            statusLabel.setText("Introduzam os vossos nomes.");
        }
    }

    /**
     * Returns to difficulty selection when Escape is pressed.
     *
     * @param event The keyboard event.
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