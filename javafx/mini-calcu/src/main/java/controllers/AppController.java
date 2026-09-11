package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AppController {
    @FXML
    private MenuButton operaciones;

    @FXML
    private TextArea n1;

    @FXML
    private TextArea n2;

    @FXML
    private MenuItem opSumar;

    @FXML
    private MenuItem opRestar;

    @FXML
    private Label resultadoOperacion;

    @FXML
    private Button btnRes;

    @FXML
    void cambiarOperacion(ActionEvent event) {
        // Cambia texto menu
        MenuItem fuente = (MenuItem) event.getSource();
        operaciones.setText(fuente.getText());
    }

    @FXML
    void calcular(ActionEvent event) {
        // 1. Obtener los números directamente de los TextArea locales
        double num1 = Double.parseDouble(n1.getText());
        double num2 = Double.parseDouble(n2.getText());
        double resultado = 0;
        String operador = operaciones.getText();


        // 2. Determinar la operación y calcular usando variables locales
        if (operador.equals(opSumar.getText())) {
            resultado = num1 + num2;
        } else if (operador.equals(opRestar.getText())) {
            resultado = num1 - num2;
        }

        // 3. Actualizar la interfaz visual
        resultadoOperacion.setText("Resultado: " + resultado);
    }
}
