package pt.ips;

import java.io.IOException;
import javafx.fxml.FXML;

/**
 * Controller associated with the primary FXML view, handling navigation
 * transitions to the secondary view.
 */
public class PrimaryController {

    /**
     * Switches the active application root view to {@code secondary.fxml}.
     *
     * @throws IOException if the {@code secondary.fxml} file cannot be found or loaded
     */
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}