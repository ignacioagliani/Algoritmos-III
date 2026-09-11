module minicalcu.minicalcu {
    requires javafx.controls;
    requires javafx.fxml;

    opens controllers to javafx.fxml;
    opens app to javafx.fxml;
    exports app;
}