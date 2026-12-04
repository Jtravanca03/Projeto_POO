module pt.ips {
    requires javafx.controls;
    requires javafx.fxml;

    opens pt.ips to javafx.fxml;
    opens pt.ips.controller to javafx.fxml;

    exports pt.ips;
}