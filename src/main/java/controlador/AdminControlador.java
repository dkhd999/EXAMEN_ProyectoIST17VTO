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
        // Creamos un modelo de tabla por defecto
        DefaultTableModel modelo = new DefaultTableModel();
        
        // Definimos las columnas (ajústalas a lo que necesite tu vista)
        modelo.addColumn("ID");
        modelo.addColumn("Nombre del Proceso");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");

        // Agregamos una fila de prueba (FALSO) para ver si funciona
        // Cuando tengas la base de datos, aquí harás el SELECT
        modelo.addRow(new Object[]{"1", "Elección Consejo 2026", "2026-02-01", "Activo"});
        modelo.addRow(new Object[]{"2", "Elección Vocales", "2025-12-15", "Finalizado"});

        // Asignamos los datos a la tabla de la vista
        tabla.setModel(modelo);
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