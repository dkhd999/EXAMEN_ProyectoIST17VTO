package vista;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.ConexionBDD;
import modelo.VotoModelo;

public class VistaEstudiante extends javax.swing.JFrame {

    // 1. VARIABLES GLOBALES
    int idEstudianteLogueado = 0;
    String correoEstudiante = ""; 
    
    // 2. CONSTRUCTOR
    public VistaEstudiante(String usuarioIdentificador) {
        initComponents(); 
        this.setLocationRelativeTo(null);
        
        // Asignamos el usuario a la variable global
        this.correoEstudiante = usuarioIdentificador;
        this.setTitle("Sistema de Votación - Usuario: " + usuarioIdentificador);

        // Cargamos los datos visuales
        cargarListasAprobadas();
    }

    // Constructor vacío
    public VistaEstudiante() {
        initComponents();
    }

    // ---------------------------------------------------------
    // 3. LÓGICA DE NEGOCIO (CARGAR DATOS)
    // ---------------------------------------------------------

    public void cargarListasAprobadas() {
        ConexionBDD objetoConexion = new ConexionBDD();
        String sql = "SELECT l.nombre_lista, l.letra_asignada, e.nombres " +
                     "FROM lista l " +
                     "INNER JOIN estudiante e ON l.id_representante = e.id_estudiante " +
                     "WHERE l.estado_lista = 'Aprobada'";

        Connection cn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            cn = objetoConexion.conectar();
            pst = cn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                String letra = rs.getString("letra_asignada");
                String nombreCandidato = rs.getString("nombres");
                String nombreLista = rs.getString("nombre_lista");

                switch (letra) {
                    case "A":
                        if (lblCandidatoA != null) lblCandidatoA.setText(nombreCandidato);
                        if (lblNombreListaA != null) lblNombreListaA.setText(nombreLista);
                        break;
                    case "B":
                        if (lblCandidatoB != null) lblCandidatoB.setText(nombreCandidato);
                        if (lblNombreListaB != null) lblNombreListaB.setText(nombreLista);
                        break;
                    case "C":
                        if (lblCandidatoC != null) lblCandidatoC.setText(nombreCandidato);
                        if (lblNombreListaC != null) lblNombreListaC.setText(nombreLista);
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al cargar listas: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (cn != null) cn.close();
            } catch (Exception ex) { }
        }
    }

    // ---------------------------------------------------------
    // 4. LÓGICA DE VOTACIÓN
    // ---------------------------------------------------------
    private void enviarVoto(String letraSeleccionada) {
    
        VotoModelo modeloVoto = new VotoModelo();

        // A. ID del Estudiante
        int idEstudiante = modeloVoto.obtenerIdEstudiante(this.correoEstudiante);
        if (idEstudiante == -1) {
            JOptionPane.showMessageDialog(this, "Error: Estudiante no encontrado en BD.");
            return;
        }

        // B. Verificar si ya votó
        if (modeloVoto.yaVoto(idEstudiante)) {
            JOptionPane.showMessageDialog(this, "⚠️ USTED YA HA VOTADO.");
            return;
        }

        // C. Obtener el Proceso Activo
        int idProceso = modeloVoto.obtenerProcesoActivo();
        if (idProceso == -1) {
            JOptionPane.showMessageDialog(this, "No hay un proceso de votación activo.");
            return;
        }

        // D. Obtener ID Lista
        int idLista = -1;
        if (!letraSeleccionada.equals("NULO")) {
            idLista = modeloVoto.obtenerIdListaPorLetra(letraSeleccionada, idProceso);
            if (idLista == -1) {
                JOptionPane.showMessageDialog(this, "La Lista " + letraSeleccionada + " no está disponible.");
                return;
            }
        } else {
            idLista = 0; 
        }

        // Confirmación
        int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Seguro que desea votar por la opción: " + letraSeleccionada + "?", 
                "Confirmar Voto", JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) return;

        // Registrar
        boolean exito = modeloVoto.registrarVotoSeguro(idProceso, idLista, idEstudiante);

        if (exito) {
            JOptionPane.showMessageDialog(this, "✅ ¡Voto registrado con ÉXITO!");
            this.dispose(); 
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error al guardar el voto.");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        lblTitulo1 = new javax.swing.JLabel();
        Btn1 = new javax.swing.JButton();
        Btn2 = new javax.swing.JButton();
        Btn3 = new javax.swing.JButton();
        lblC = new javax.swing.JLabel();
        lblA = new javax.swing.JLabel();
        lblB = new javax.swing.JLabel();
        btnNulo = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lblCandidatoA = new javax.swing.JLabel();
        lblNombreListaA = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblNombreListaB = new javax.swing.JLabel();
        lblCandidatoB = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblCandidatoC = new javax.swing.JLabel();
        lblNombreListaC = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 102, 102));
        lblTitulo1.setText("Elecciones Presidenciales Consejo Estudiantil Instituto Superior Tecnológico 17 de Julio ");

        Btn1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn1.setText("Votar");
        Btn1.addActionListener(this::Btn1ActionPerformed);

        Btn2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn2.setText("Votar");
        Btn2.addActionListener(this::Btn2ActionPerformed);

        Btn3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn3.setText("Votar");
        Btn3.addActionListener(this::Btn3ActionPerformed);

        lblC.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblC.setText("Lista C");

        lblA.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblA.setText("Lista A");

        lblB.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblB.setText("Lista B");

        btnNulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNulo.setForeground(new java.awt.Color(204, 0, 0));
        btnNulo.setText("Votar Nulo");
        btnNulo.addActionListener(this::btnNuloActionPerformed);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblCandidatoA.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCandidatoA.setText("Nombre completo:");

        lblNombreListaA.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNombreListaA.setText("Nombre de la Lista:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombreListaA)
                    .addComponent(lblCandidatoA))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblCandidatoA)
                .addGap(50, 50, 50)
                .addComponent(lblNombreListaA)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNombreListaB.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNombreListaB.setText("Nombre de la Lista:");

        lblCandidatoB.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCandidatoB.setText("Nombre completo:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(84, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombreListaB)
                    .addComponent(lblCandidatoB))
                .addGap(66, 66, 66))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(lblCandidatoB)
                .addGap(49, 49, 49)
                .addComponent(lblNombreListaB)
                .addContainerGap(69, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblCandidatoC.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCandidatoC.setText("Nombre completo:");

        lblNombreListaC.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNombreListaC.setText("Nombre de la Lista:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(74, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombreListaC)
                    .addComponent(lblCandidatoC))
                .addGap(72, 72, 72))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(lblCandidatoC)
                .addGap(57, 57, 57)
                .addComponent(lblNombreListaC)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(lblA)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblB)
                .addGap(313, 313, 313)
                .addComponent(lblC)
                .addGap(147, 147, 147))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(83, 83, 83)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 52, Short.MAX_VALUE)
                .addComponent(lblTitulo1)
                .addGap(42, 42, 42))
            .addGroup(layout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(Btn1)
                .addGap(318, 318, 318)
                .addComponent(Btn2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Btn3)
                .addGap(132, 132, 132))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnNulo)
                .addGap(476, 476, 476))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblTitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblA, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblC)
                        .addComponent(lblB)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn3)
                    .addComponent(Btn2)
                    .addComponent(Btn1))
                .addGap(27, 27, 27)
                .addComponent(btnNulo)
                .addContainerGap(61, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2ActionPerformed
      enviarVoto("B");
    }//GEN-LAST:event_Btn2ActionPerformed

    private void Btn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn3ActionPerformed
       enviarVoto("C");
    }//GEN-LAST:event_Btn3ActionPerformed

    private void Btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1ActionPerformed
      enviarVoto("A");
    }//GEN-LAST:event_Btn1ActionPerformed

    private void btnNuloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuloActionPerformed
        enviarVoto("NULO");
    }//GEN-LAST:event_btnNuloActionPerformed

  // 7. MAIN
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(VistaEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaEstudiante("1700000000").setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn1;
    private javax.swing.JButton Btn2;
    private javax.swing.JButton Btn3;
    private javax.swing.JButton btnNulo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JLabel lblA;
    private javax.swing.JLabel lblB;
    private javax.swing.JLabel lblC;
    private javax.swing.JLabel lblCandidatoA;
    private javax.swing.JLabel lblCandidatoB;
    private javax.swing.JLabel lblCandidatoC;
    private javax.swing.JLabel lblNombreListaA;
    private javax.swing.JLabel lblNombreListaB;
    private javax.swing.JLabel lblNombreListaC;
    private javax.swing.JLabel lblTitulo1;
    // End of variables declaration//GEN-END:variables

}
