
package vista;

import static com.mysql.cj.conf.PropertyKey.logger;
import javax.swing.JOptionPane;
import modelo.PostulacionModelo;
import vista.VistaBienvenida;

public class VistaPostulacion extends javax.swing.JFrame {
    // VARIABLE IMPORTANTE: Aquí guardaremos quién está intentando postular
    // (En el futuro, este ID te lo debe pasar la ventana de Login)
    // --- PEGA ESTO DENTRO DEL EVENTO DEL BOTÓN 'btnPostular' ---
    // (Normalmente se llama btnPostularActionPerformed)
    // El botón Cancelar es simple
    public int idEstudianteLogueado;
    
    public VistaPostulacion(int idEstudiante) {
        this.idEstudianteLogueado = idEstudiante; // Guardamos el ID real
        initComponents();
        this.setLocationRelativeTo(null);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombreLista = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbLetra = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtPlanTrabajo = new javax.swing.JTextArea();
        btnPostular = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setForeground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 102, 102));
        jLabel1.setText("POSTULACIÓN PARA LA PRESIDENCIA DEL CONSEJO ESTUDIANTIL");

        jLabel2.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        jLabel2.setText("Nombre de la Lista:");

        jLabel3.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        jLabel3.setText("Letra Asignada:");

        cmbLetra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione:", "A ", "B ", "C" }));

        jLabel4.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        jLabel4.setText("Plan de Trabajo y Propuestas:");

        txtPlanTrabajo.setColumns(20);
        txtPlanTrabajo.setLineWrap(true);
        txtPlanTrabajo.setRows(5);
        jScrollPane1.setViewportView(txtPlanTrabajo);

        btnPostular.setBackground(new java.awt.Color(0, 255, 0));
        btnPostular.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPostular.setText("ENVIAR POSTULACIÓN");
        btnPostular.addActionListener(this::btnPostularActionPerformed);

        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 0, 0));
        jLabel5.setText("Solo envie el link de las propuestas y en formato pdf");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 0, 0));
        jLabel6.setText("Nota:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5)))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(btnPostular)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addComponent(cmbLetra, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(txtNombreLista, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))))
                .addContainerGap(122, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(23, 23, 23)
                .addComponent(txtNombreLista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(cmbLetra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(94, 94, 94)
                .addComponent(jLabel4)
                .addGap(7, 7, 7)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPostular)
                    .addComponent(btnCancelar))
                .addGap(71, 71, 71))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, 
                "¿Está seguro que desea cancelar la postulación y salir?", 
                "Confirmar Salida", 
                javax.swing.JOptionPane.YES_NO_OPTION, 
                javax.swing.JOptionPane.QUESTION_MESSAGE);

        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            this.dispose(); 
            
            // Reiniciar flujo MVC
            modelo.BienvenidaModelo modelo = new modelo.BienvenidaModelo();
            vista.VistaBienvenida vista = new vista.VistaBienvenida();
            controlador.BienvenidaControlador control = new controlador.BienvenidaControlador(vista, modelo);
            control.iniciar(); 
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnPostularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPostularActionPerformed
       // 1. OBTENER DATOS DEL FORMULARIO
        String nombreLista = txtNombreLista.getText().trim();
        String planTrabajo = txtPlanTrabajo.getText().trim();
        String letra = "";
        
        if (cmbLetra.getSelectedIndex() > 0) {
             letra = cmbLetra.getSelectedItem().toString().trim();
        }

        // 2. VALIDACIONES VISUALES
        if (nombreLista.isEmpty() || planTrabajo.isEmpty() || letra.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Por favor, complete todos los campos (Nombre, Letra y Plan).",
                "Campos Incompletos",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. INSTANCIAR MODELO
        PostulacionModelo modelo = new PostulacionModelo();
        
        // 4. VALIDACIÓN DE REQUISITOS
        String resultadoValidacion = modelo.validarRequisitosCandidato(this.idEstudianteLogueado);

        if (!resultadoValidacion.equals("OK")) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                resultadoValidacion, 
                "Requisitos No Cumplidos", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return; 
        }

        // 5. CONFIRMACIÓN Y GUARDADO
        int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro que desea oficializar su postulación?\nUna vez enviada no se podrá modificar.",
                "Confirmar Postulación",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
             boolean exito = modelo.registrarLista(nombreLista, letra, planTrabajo, this.idEstudianteLogueado);
             
             if (exito) {
                 JOptionPane.showMessageDialog(this, "¡Felicidades! Tu lista ha sido registrada correctamente.");
                 this.dispose(); 
                 
                 // Volver al Login (Opcional)
                 new controlador.BienvenidaControlador(new vista.VistaBienvenida(), new modelo.BienvenidaModelo()).iniciar();
             } else {
                 JOptionPane.showMessageDialog(this, "Error al guardar. Verifica que no tengas ya una lista registrada o intenta más tarde.");
             }
        }
    }//GEN-LAST:event_btnPostularActionPerformed

    public static void main(String args[]) {
        // ... (código anterior del look and feel) ...

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // CORRECCIÓN: Le pasamos un ID '1' de prueba para que compile
                new VistaPostulacion(1).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnPostular;
    private javax.swing.JComboBox<String> cmbLetra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtNombreLista;
    private javax.swing.JTextArea txtPlanTrabajo;
    // End of variables declaration//GEN-END:variables
}
