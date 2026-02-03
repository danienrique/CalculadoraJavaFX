package alonso.daniel.lacalculadorafx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class PrimaryController implements Initializable{
    String operando;
    String valor1;
    String valor2;
    @FXML
    private TextField Visor;
    @FXML
    private Button C;
    @FXML
    private Button D;
    @FXML
    private Button Porcentaje;
    @FXML
    private Button Division;
    @FXML
    private Button Multiplicar;
    @FXML
    private Button Restar;
    @FXML
    private Button Sumar;
    @FXML
    private Button Igual;
    @FXML
    private Button Masmenos;
    @FXML
    private Button Punto;
    @FXML
    private Button cero;
    @FXML
    private Button uno;
    @FXML
    private Button dos;
    @FXML
    private Button tres;
    @FXML
    private Button cuatro;
    @FXML
    private Button cinco;
    @FXML
    private Button seis;
    @FXML
    private Button siete;
    @FXML
    private Button ocho;
    @FXML
    private Button nueve;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    @FXML
    public void pulsar(){
        
    }
    @FXML
    public void calcular(){
        if(valor1.isEmpty()&&valor2.isEmpty()&&operando.isEmpty()){
            Alert alertaError = new Alert(Alert.AlertType.ERROR);
            alertaError.setTitle("Error");
            alertaError.setContentText("Falta de valores, error");
        } else{
            try {
            // 2. Convertir los String a números
            double num1 = Double.parseDouble(valor1);
            double num2 = Double.parseDouble(valor2);
            double resultado = 0;

            // 3. Switch para aplicar la operación
            switch (operando) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        throw new ArithmeticException("División por cero");
                    }
                    resultado = num1 / num2;
                    break;
                case "%":
                    resultado = num1 % num2;
                    break;
                default:
                    return;
            }
        } catch (NumberFormatException e) {
            // Error si los strings no son números válidos
            System.out.println("Error: Uno de los valores no es un número válido.");
        } catch (ArithmeticException e) {
            // Error específico para la división por cero
            System.out.println("Error: No se puede dividir por cero.");
        }
        }
    }
}

