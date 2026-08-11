package guia4.ejercicio1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class Ejercicio1Controller {

    @FXML
    private TextArea campoNombre;

    @FXML
    private Label labelSaludo;

    @FXML
    private void handleSaludar() {
        String nombre = campoNombre.getText();
        System.out.println(nombre);
        labelSaludo.setText("Hola, " + nombre + "!");
    }
}
