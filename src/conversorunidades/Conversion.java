/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conversorunidades;

/**
 *
 * @author Holam
 */
public class Conversion {
    private double valorOriginal;
    private String unidadOrigen;
    private double valorConvertido;
    private String unidadDestino;
    public Conversion(double valorOriginal, String unidadOrigen, double valorConvertido, String unidadDestino){
         this.valorOriginal = valorOriginal;
        this.unidadOrigen = unidadOrigen;
        this.valorConvertido = valorConvertido;
        this.unidadDestino = unidadDestino; 
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public String getUnidadOrigen() {
        return unidadOrigen;
    }

    public double getValorConvertido() {
        return valorConvertido;
    }

    public String getUnidadDestino() {
        return unidadDestino;
    }
    
}
