/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendatareas;

/**
 *
 * @author pg610
 */
public class ListaTareas {

    private AgendaTarea[] tareas = new AgendaTarea[30];

    public AgendaTarea[] getTareas() {
        return tareas;
    }

    public int CantidadTareas() {
        int cont = 0;

        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                cont++;
            }
        }

        return cont;
    }

    public void agregar(String tarea) {
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] == null) {
                tareas[i] = new AgendaTarea(tarea);
                break;
            }
        }
    }

    public void eliminar(String tarea) {
        for (int i = 0; i < tareas.length; i++) {

            if (tareas[i] != null &&
                tareas[i].getTarea().equals(tarea)) {

                for (int j = i; j < tareas.length - 1; j++) {
                    tareas[j] = tareas[j + 1];
                }

                tareas[tareas.length - 1] = null;
                break;
            }
        }
    }

    public void completar(String tarea) {
        for (int i = 0; i < tareas.length; i++) {

            if (tareas[i] != null &&
                tareas[i].getTarea().equals(tarea)) {

                tareas[i].setEstado(true);
                break;
            }
        }
    }
}