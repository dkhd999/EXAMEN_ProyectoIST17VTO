package vista;

import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VistaBienvenida extends javax.swing.JFrame {

    public VistaBienvenida() {
        initComponents(); 
        this.setTitle("Sistema de Votación - Login");
        this.setLocationRelativeTo(null);
    }

    // --- GETTERS (Estos permiten al controlador leer los datos si se necesita) ---
    public JTextField getTxtUsuario() {
        return TxtUsuario;
    }

    public JPasswordField getPasswordContrasenia() {
        return PasswordContrasenia;
    }

    public JButton getBtnIniciar() {
        return BtnIniciar;
    }

    // -------------------------------------------------------------
    // LÓGICA DEL BOTÓN INICIAR SESIÓN
    // -------------------------------------------------------------
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        lblBienvenida = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        TxtUsuario = new javax.swing.JTextField();
        lblComoIniciar = new javax.swing.JLabel();
        lblContraseña = new javax.swing.JLabel();
        lblIst = new javax.swing.JLabel();
        PasswordContrasenia = new javax.swing.JPasswordField();
        BtnIniciar = new javax.swing.JButton();
        btnVerResultados = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 102, 102));
        lblBienvenida.setText("Bienvenido al Sistema de Votación Presidencial del Consejo Estudiantil  ");

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblUsuario.setText("Correo Institucional:");

        TxtUsuario.addActionListener(this::TxtUsuarioActionPerformed);

        lblComoIniciar.setFont(new java.awt.Font("Segoe UI Emoji", 0, 18)); // NOI18N
        lblComoIniciar.setForeground(new java.awt.Color(255, 51, 51));
        lblComoIniciar.setText("Por favor Ingrese sus credenciales");

        lblContraseña.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblContraseña.setText("Contraseña:");

        lblIst.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        lblIst.setForeground(new java.awt.Color(255, 102, 102));
        lblIst.setText("Instituto Superior Tecnológico 17 de Julio");

        BtnIniciar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        BtnIniciar.setText("Iniciar Sesión");
        BtnIniciar.addActionListener(this::BtnIniciarActionPerformed);

        btnVerResultados.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnVerResultados.setText("Ver Resultados");
        btnVerResultados.addActionListener(this::btnVerResultadosActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBienvenida)
                            .addComponent(lblComoIniciar)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblContraseña)
                                    .addComponent(lblUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(86, 86, 86)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TxtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(PasswordContrasenia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(197, 197, 197)
                        .addComponent(lblIst)))
                .addContainerGap(64, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnIniciar)
                .addGap(138, 138, 138)
                .addComponent(btnVerResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(223, 223, 223))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblBienvenida, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblIst)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(lblComoIniciar)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TxtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsuario))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PasswordContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblContraseña))
                .addGap(78, 78, 78)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnIniciar)
                    .addComponent(btnVerResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(70, 70, 70))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIniciarActionPerformed
    // --- AGREGA ESTO AL PRINCIPIO ---
        // Desactiva el botón inmediatamente para evitar doble clic
        BtnIniciar.setEnabled(false); 
        // --------------------------------

        String usuario = TxtUsuario.getText();
        String password = new String(PasswordContrasenia.getPassword());

        if (usuario.isEmpty() || password.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Llene todos los campos");
            BtnIniciar.setEnabled(true); // Reactivar si hubo error
            return;
        }

        // ... resto de tu código ...
        
        // (Recuerda reactivar el botón si el login falla al final del método)
         // 3. SI LLEGA AQUÍ...
        BtnIniciar.setEnabled(true); // Reactivar
    }//GEN-LAST:event_BtnIniciarActionPerformed

    private void TxtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtUsuarioActionPerformed

    private void btnVerResultadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerResultadosActionPerformed
     // 1. Instanciamos el modelo para verificar fechas
    modelo.VotoModelo logica = new modelo.VotoModelo();
    
    // ID de tu proceso actual (o recupéralo de una variable global)
    int idProceso = 104; 

    // 2. Verificamos si ya acabó la elección
    if (logica.yaFinalizoProceso(idProceso)) {
        
        // SI YA ACABÓ: Abrimos la ventana de resultados
        vista.VistaResultadosFinales ventana = new vista.VistaResultadosFinales();
        ventana.setVisible(true);
        
    } else {
        // SI NO HA ACABADO:
        // Opción A: Si eres Admin, tal vez quieras verlo igual (fuerzas la entrada)
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, 
                "El proceso aún no termina. ¿Deseas ver los resultados parciales?", 
                "Advertencia", 
                javax.swing.JOptionPane.YES_NO_OPTION);
                
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            vista.VistaResultadosFinales ventana = new vista.VistaResultadosFinales();
            ventana.setVisible(true);
        }
    }
    }//GEN-LAST:event_btnVerResultadosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton BtnIniciar;
    public javax.swing.JPasswordField PasswordContrasenia;
    public javax.swing.JTextField TxtUsuario;
    private javax.swing.JButton btnVerResultados;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblComoIniciar;
    private javax.swing.JLabel lblContraseña;
    private javax.swing.JLabel lblIst;
    private javax.swing.JLabel lblUsuario;
    // End of variables declaration//GEN-END:variables
}
