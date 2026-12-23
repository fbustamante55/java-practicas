/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package monedas;

/**
 *
 * @author Fabia
 */
import javax.swing.JOptionPane;

public class MONEDAS {
    public static void main(String[] args) {
        // Pedir cantidad en pesos
        String input = JOptionPane.showInputDialog("Ingrese la cantidad en pesos:");

        try {
            double pesos = Double.parseDouble(input);

            // Preguntar si desea usar tasas fijas o ingresar manualmente
            int opcionTasa = JOptionPane.showConfirmDialog(null, "¿Desea ingresar manualmente las tasas de conversión?", "Opciones", JOptionPane.YES_NO_OPTION);

            double tasaUSD = 0.00026, tasaEUR = 0.00024, tasaGBP = 0.00021, tasaJPY = 0.038, tasaBRL = 0.0013;

            if (opcionTasa == JOptionPane.YES_OPTION) {
                tasaUSD = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tasa de conversión para USD:"));
                tasaEUR = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tasa de conversión para EUR:"));
                tasaGBP = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tasa de conversión para GBP:"));
                tasaJPY = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tasa de conversión para JPY:"));
                tasaBRL = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la tasa de conversión para BRL:"));
            }

            // Pedir tipo de moneda a convertir
            String moneda = JOptionPane.showInputDialog(
                "Ingrese la moneda a la que desea convertir:\n" +
                "USD - Dólar\nEUR - Euro\nGBP - Libra\nJPY - Yen\nBRL - Real"
            );

            double resultado = 0;
            String monedaNombre = "";

            // Conversión con tasas personalizadas o fijas
            if (moneda.equalsIgnoreCase("USD")) {
                resultado = pesos * 0.049;
                monedaNombre = "Dólares";
            } else if (moneda.equalsIgnoreCase("EUR")) {
                resultado = pesos * 0.045;
                monedaNombre = "Euros";
            } else if (moneda.equalsIgnoreCase("GBP")) {
                resultado = pesos * 0.038;
                monedaNombre = "Libras";
            } else if (moneda.equalsIgnoreCase("JPY")) {
                resultado = pesos * 7.29;
                monedaNombre = "Yenes";
            } else if (moneda.equalsIgnoreCase("BRL")) {
                resultado = pesos * 0.27;
                monedaNombre = "Reales";
            } else {
                JOptionPane.showMessageDialog(null, "Moneda no válida", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Mostrar resultado
            JOptionPane.showMessageDialog(null, "Resultado: " + String.format("%.2f", resultado) + " " + monedaNombre);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


            
            

