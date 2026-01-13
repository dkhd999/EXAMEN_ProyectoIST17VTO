package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;             // Importante para la tabla
import javax.swing.table.DefaultTableModel; // Importante para los datos
import vista.VistaAdmin;
import vista.VistaBienvenida;
import modelo.BienvenidaModelo;

public class AdminControlador implements ActionListener {
    
    private final VistaAdmin vista;

    public AdminControlador(VistaAdmin vista) {
        this.vista = vista;
        
        // Si tienes botones en la vista Admin que quieras escuchar, agrégalos aquí.
        // Ejemplo:
        // this.vista.btnCrearProceso.addActionListener(this);
    }

    public void iniciar() {
        vista.setTitle("Panel Administrativo - Gestión de Elecciones");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        
        // Si tu vista tiene una tabla llamada 'tblProcesos', puedes intentar cargarla aquí
        // cargarTablaProcesos(vista.getTblProcesos()); 
    }

    // --- ESTE ES EL MÉTODO QUE FALTABA Y CAUSABA EL ERROR ---
    public void cargarTablaProcesos(JTable tabla) {
        try {
        // 1. Instanciamos el modelo (la clase que sabe hablar con la BDD)
        modelo.AdminModelo adminModelo = new modelo.AdminModelo();
        
        // 2. Le pedimos los datos REALES
        // Asegúrate de haber pegado el método 'obtenerTodosLosProcesos' en AdminModelo como te dije antes
        javax.swing.table.DefaultTableModel datosReales = adminModelo.obtenerTodosLosProcesos();
        
        // 3. Si la base de datos devolvió algo, actualizamos la tabla visual
        if (datosReales != null) {
            tabla.setModel(datosReales);
        } else {
            System.out.println("La consulta devolvió null (verifica tu conexión).");
        }
        
    } catch (Exception e) {
        System.out.println("Error en el controlador al cargar procesos: " + e);
     }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Lógica de los botones de la vista Admin
        
        // Ejemplo de botón salir (si tu botón se llama btnSalir):
        /*
        if (e.getSource() == vista.getBtnSalir()) {
            vista.dispose();
            // Regresar al login...
        }
        */
    }
}