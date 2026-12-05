package pt.ips;

import java.io.IOException;
import javafx.fxml.FXML;

/**
 * Controller associated with the secondary FXML view, handling navigation
 * transitions back to the primary view.
 */
public class SecondaryController {

    /**
     * Switches the active application root view to {@code primary.fxml}.
     *
     * @throws IOException if the {@code primary.fxml} file cannot be found or loaded
     */
    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}