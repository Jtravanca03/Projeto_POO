/**
 * Defines the Java Platform Module System (JPMS) descriptor for the Kingdom Duel application.
 * Configures required JavaFX modules, opens view and controller packages for FXML reflection,
 * and exports the main application package.
 */
module pt.ips {
    requires javafx.controls;
    requires javafx.fxml;

    opens pt.ips to javafx.fxml;
    opens pt.ips.controller to javafx.fxml;

    exports pt.ips;
}