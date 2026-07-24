/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendatareas;

/**
 *
 * @author pg610
 */
public class AgendaTarea {
    private String tarea;
    private boolean estado;

    public String getTarea() {
        return tarea;
    }

    public boolean isEstado() {
        return estado;
    }
    
    public void setEstado(boolean estado){
    this.estado=estado;
    }

    public AgendaTarea(String tarea) {
        this.tarea = tarea;
        this.estado = false;
        
    }
   
    
    
           
    
    
    
    
    
}
