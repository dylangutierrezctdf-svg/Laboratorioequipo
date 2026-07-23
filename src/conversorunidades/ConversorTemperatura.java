/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conversorunidades;

/**
 *
 * @author Holam
 */
public class ConversorTemperatura {
    public double convertir(double valor, String unidadOrigen, String unidadDestino){
       double celsius = 0;
       if (unidadOrigen.equals("Celsius")) {
            celsius = valor;
        } else if (unidadOrigen.equals("Fahrenheit")) {
            celsius = (valor - 32) * 5.0 / 9.0;
        } else if (unidadOrigen.equals("Kelvin")) {
            celsius = valor - 273.15;
        } else if (unidadOrigen.equals("Rankine")) {
            celsius = (valor - 491.67) * 5.0 / 9.0;
        }
    }
}
