package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import modelo.VotoModelo;

public class VistaResultadosFinales extends javax.swing.JFrame {

    VotoModelo modelo = new VotoModelo();

    public VistaResultadosFinales() {
        initComponents();
        this.setLocationRelativeTo(null); // Centrar en pantalla
        this.setTitle("Escrutinio y Resultados");
        cargarYCalcular();
    }

    private void cargarYCalcular() {
        // 1. Obtener los datos de la Base de Datos
        DefaultTableModel datos = modelo.obtenerResultadosVotacion();
        tblResultados.setModel(datos);

        // 2. Calcular quién ganó (Lógica en Java)
        String ganadorNombre = "Empate / Sin Votos";
        int maxVotos = -1;
        boolean empate = false;

        // Recorremos la tabla para encontrar el mayor número
        for (int i = 0; i < datos.getRowCount(); i++) {
            String opcion = datos.getValueAt(i, 0).toString(); // Nombre (ej: Lista A)
            int votos = Integer.parseInt(datos.getValueAt(i, 1).toString()); // Cantidad

            // Ignoramos los NULOS para declarar un ganador "oficial"
            if (opcion.equalsIgnoreCase("NULOS")) {
                continue;
            }

            if (votos > maxVotos) {
                maxVotos = votos;
                ganadorNombre = opcion;
                empate = false;
            } else if (votos == maxVotos && maxVotos > 0) {
                empate = true; // Hay empate técnico
            }
        }

        // 3. Mostrar el resultado visualmente
        if (maxVotos == 0 || maxVotos == -1) {
            lblGanador.setText("ESPERANDO VOTOS...");
            lblGanador.setForeground(Color.GRAY);
            panelGanador.setBackground(new Color(240, 240, 240));
        } else if (empate) {
            lblGanador.setText("¡HAY UN EMPATE!");
            lblGanador.setForeground(new Color(204, 102, 0)); // Naranja
            panelGanador.setBackground(new Color(255, 229, 204));
        } else {
            lblGanador.setText("GANADOR: " + ganadorNombre.toUpperCase());
            lblGanador.setForeground(new Color(0, 102, 51)); // Verde oscuro
            panelGanador.setBackground(new Color(204, 255, 204));
        }
        
        // Estilo de la tabla
        tblResultados.setRowHeight(30);
        tblResultados.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tblResultados.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGanador = new javax.swing.JLabel();
        panelGanador = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResultados = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblGanador.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblGanador.setForeground(new java.awt.Color(255, 51, 51));
        lblGanador.setText("RESULTADOS");

        tblResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblResultados);

        javax.swing.GroupLayout panelGanadorLayout = new javax.swing.GroupLayout(panelGanador);
        panelGanador.setLayout(panelGanadorLayout);
        panelGanadorLayout.setHorizontalGroup(
            panelGanadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelGanadorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 592, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelGanadorLayout.setVerticalGroup(
            panelGanadorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelGanadorLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 319, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(174, 174, 174)
                .addComponent(panelGanador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(223, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblGanador, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(342, 342, 342))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(lblGanador)
                .addGap(18, 18, 18)
                .addComponent(panelGanador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(183, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
 public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new VistaResultadosFinales().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGanador;
    private javax.swing.JPanel panelGanador;
    private javax.swing.JTable tblResultados;
    // End of variables declaration//GEN-END:variables
}
