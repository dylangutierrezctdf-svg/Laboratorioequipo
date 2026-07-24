/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendatareas;

/**
 *
 * @author pg610
 */
public class controladorAgenda {

    private ListaTareas ListaTareas;

    public ListaTareas getListatareas() {
        return ListaTareas;
    }

    public controladorAgenda() {
        this.ListaTareas = new ListaTareas();
    }

    public void agregar(String descripcion){
        ListaTareas.agregar(descripcion);
    }

    public void eliminar(String descripcion){
        ListaTareas.eliminar(descripcion);
    }

    public void completar(String descripcion){
        ListaTareas.completar(descripcion);
    }

}

