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

    private ListaTareas listaTareas;

    public controladorAgenda() {
        this.listaTareas = new ListaTareas();
    }

    public ListaTareas getListatareas() {
        return listaTareas;
    }

    public void agregar(String tarea) {
        listaTareas.agregar(tarea);
    }

    public void eliminar(String tarea) {
        listaTareas.eliminar(tarea);
    }

    public void completar(String tarea) {
        listaTareas.completar(tarea);
    }

 
    public boolean estaCompletada(String tarea) {
        for (AgendaTarea t : listaTareas.getTareas()) {
            if (t != null && t.getTarea().equals(tarea)) {
                return t.isEstado();
            }
        }
        return false;
    }
}
