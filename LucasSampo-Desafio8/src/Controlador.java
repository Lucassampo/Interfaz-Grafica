/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno
 */

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class Controlador {
    private final Modelo.Conversor modelo;  
    private final Desafio11 vista;

     public Controlador(Modelo.Conversor modelo, Desafio11 vista) {
        this.modelo = modelo;
        this.vista = vista;

        // Modelo del combo:
        vista.getCbConversion().setModel(new DefaultComboBoxModel<>(
            new String[] { "Celsius → Fahrenheit", "Fahrenheit → Celsius" }
        ));

        // Eventos
        vista.getCbConversion().addActionListener(e -> convertir());
        vista.getTxtEntrada().addActionListener(e -> convertir());
    }

     private void convertir() {
        try {
            String raw = vista.getTxtEntrada().getText().trim().replace(",", ".");
            double valor = Double.parseDouble(raw);
            double resultado = (vista.getCbConversion().getSelectedIndex() == 0)
                    ? modelo.celsiusAFahrenheit(valor)
                    : modelo.fahrenheitACelsius(valor);

            vista.getTxtSalida().setText(String.format("%.2f", resultado));
        } catch (NumberFormatException ex) {
            vista.getTxtSalida().setText("");
            JOptionPane.showMessageDialog(vista,
                "Ingrese un número válido (por ej. 23.5).",
                "Error de formato",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
