/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package editortexto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author ylpjk
 */
public class ControladorEditor {
   

    private FrmVistaEditor vista;
    private GestorArchivo gestor;
    private ArchivoTexto modeloArchivo;

    public ControladorEditor(FrmVistaEditor vista) {
        this.vista = vista;
        this.gestor = new GestorArchivo();
        this.modeloArchivo = new ArchivoTexto();

        
        if (this.vista.getBtAbrir() != null) {
            this.vista.getBtAbrir().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    abrirArchivo();
                }
            });
        }

       
        if (this.vista.getBtGuardar() != null) {
            this.vista.getBtGuardar().addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    guardarArchivo();
                }
            });
        }
    }

    
    private void abrirArchivo() {
        JFileChooser selector = new JFileChooser();
        int resultado = selector.showOpenDialog(vista);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = selector.getSelectedFile();
            String ruta = archivoSeleccionado.getAbsolutePath();
            String nombre = archivoSeleccionado.getName();

           
            String contenido = gestor.abrirArchivo(ruta);

            
            modeloArchivo.setRuta(ruta);
            modeloArchivo.setNombre(nombre);
            modeloArchivo.setContenido(contenido);
            
            this.vista.getPlTxtEditor().setText(contenido);
            
            JOptionPane.showMessageDialog(vista, "Archivo cargado con éxito: " + nombre);
        }
    }

    private void guardarArchivo() {
        JFileChooser selector = new JFileChooser();
        int resultado = selector.showSaveDialog(vista);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoAGuardar = selector.getSelectedFile();
            String ruta = archivoAGuardar.getAbsolutePath();
            String contenido = this.vista.getPlTxtEditor().getText();

            boolean exito = gestor.guardarArchivo(ruta, contenido);

            if (exito) {
                modeloArchivo.setRuta(ruta);
                modeloArchivo.setNombre(archivoAGuardar.getName());
                modeloArchivo.setContenido(contenido);

                JOptionPane.showMessageDialog(vista, "Archivo guardado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al guardar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}


  


