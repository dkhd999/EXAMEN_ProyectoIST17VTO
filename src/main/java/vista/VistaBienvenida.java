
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

    // --- GETTERS (Estos permiten al controlador leer los datos) ---
    public JTextField getTxtUsuario() {
        return TxtUsuario;
    }

    public JPasswordField getPasswordContrasenia() {
        return PasswordContrasenia;
    }

    public JButton getBtnIniciar() {
        return BtnIniciar;
    }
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

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 102, 102));
        lblBienvenida.setText("Bienvenido al Sistema de Votación Presidencial del Consejo Estudiantil  ");

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblUsuario.setText("Correo Institucional:");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblContraseña)
                            .addComponent(lblUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PasswordContrasenia, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblComoIniciar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblIst)
                        .addGap(204, 204, 204))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(BtnIniciar)
                        .addGap(361, 361, 361))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(60, Short.MAX_VALUE)
                .addComponent(lblBienvenida)
                .addGap(45, 45, 45))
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
                .addGap(88, 88, 88)
                .addComponent(BtnIniciar)
                .addGap(60, 60, 60))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIniciarActionPerformed
    
    }//GEN-LAST:event_BtnIniciarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton BtnIniciar;
    public javax.swing.JPasswordField PasswordContrasenia;
    public javax.swing.JTextField TxtUsuario;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblComoIniciar;
    private javax.swing.JLabel lblContraseña;
    private javax.swing.JLabel lblIst;
    private javax.swing.JLabel lblUsuario;
    // End of variables declaration//GEN-END:variables
}
