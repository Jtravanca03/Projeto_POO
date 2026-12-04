package pt.ips.controller;

import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import pt.ips.App;
import pt.ips.model.GameConfiguration;

import java.io.IOException;

/**
 * Controls the difficulty selection screen.
 */
public class DifficultyController {

    /**
     * Selects the Normal difficulty.
     *
     * @throws IOException If the next view cannot be loaded.
     */
    @FXML
    private void onNormalClick() throws IOException {
        selectDifficulty("Normal");
    }

    /**
     * Selects the Hard difficulty.
     *
     * @throws IOException If the next view cannot be loaded.
     */
    @FXML
    private void onHardClick() throws IOException {
        selectDifficulty("Hard");
    }

    /**
     * Stores the configuration and opens player selection.
     *
     * @param difficulty The selected difficulty.
     * @throws IOException If the next view cannot be loaded.
     */
    private void selectDifficulty(String difficulty)
            throws IOException {

        GameConfiguration config =
                new GameConfiguration(difficulty);

        App.setGameConfiguration(config);
        App.setRoot("players");
    }

    /**
     * Returns to the main menu when Escape is pressed.
     *
     * @param event The keyboard event.
     * @throws IOException If the view cannot be loaded.
     */
    @FXML
    private void onKeyPressed(KeyEvent event) throws IOException {

        if (event.getCode() == KeyCode.ESCAPE) {
            event.consume();
            App.setRoot("menu");
        }
    }
}