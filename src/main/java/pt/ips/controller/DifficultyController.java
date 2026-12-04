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
     */
    @FXML
    private void onNormalClick() {
        selectDifficulty("Normal");
    }

    /**
     * Selects the Hard difficulty.
     */
    @FXML
    private void onHardClick() {
        selectDifficulty("Hard");
    }

    /**
     * Creates and stores the selected game configuration.
     *
     * @param difficulty The selected difficulty.
     */
    private void selectDifficulty(String difficulty) {
        GameConfiguration config =
                new GameConfiguration(difficulty);

        App.setGameConfiguration(config);

        System.out.println("Difficulty: " + config.getDifficulty());
        System.out.println("Initial HP: " + config.getInitialHp());
        System.out.println("Defense bonus: " + config.getDefenseBonus());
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