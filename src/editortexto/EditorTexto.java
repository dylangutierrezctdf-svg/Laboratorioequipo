/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package editortexto;

/**
 *
 * @author ylpjk
 */
public class EditorTexto {
    
    public static void main(String[] args) {

        FrmVistaEditor vista = new FrmVistaEditor();
        ControladorEditor controlador = new ControladorEditor(vista);

        vista.setVisible(true);

    }
}
       

