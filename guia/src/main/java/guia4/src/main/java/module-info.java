module guia4 {
    requires javafx.controls;
    requires javafx.fxml;

    opens guia4.ejercicio1 to javafx.fxml;
    exports guia4.ejercicio1;
}