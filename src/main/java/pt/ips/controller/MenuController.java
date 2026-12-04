
package pt.ips.controller;

import javafx.fxml.FXML;
import pt.ips.App;

import java.io.IOException;

/**
 * Controls the main menu of the game.
 */
public class MenuController {

    /**
     * Opens the difficulty selection screen.
     *
     * @throws IOException If the view cannot be loaded.
     */
    @FXML
    private void onPlayClick() throws IOException {
        App.setRoot("difficulty");
    }
}
