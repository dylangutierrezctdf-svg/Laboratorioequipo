/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package editortexto;

/**
 *
 * @author ylpjk
 */
public class ArchivoTexto {
    private String ruta;
    private String nombre;
    private String contenido;

    public String getRuta() {
        return ruta;
    }

    public String getNombre() {
        return nombre;
    }

    public String isContenido() {
        return contenido;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setContenido(String modificado) {
        this.contenido = modificado;
    }

    public ArchivoTexto() {
        this.ruta = "Sin ruta";
        this.nombre = "Sin titulo";
        this.contenido = "Sin contenido";
    }
    
    
    
}
