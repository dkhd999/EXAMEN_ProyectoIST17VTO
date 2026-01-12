package vista;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import modelo.VotoModelo;
import modelo.ConexionBDD; // Asegúrate de tener esto

public class VistaEstudiante extends javax.swing.JFrame {
    int idEstudianteLogueado = 0;
    String cedulaUsuario = "";
    // Variables para las FOTOS (Las creamos aquí manual para que funcione)
    VotoModelo modelo = new VotoModelo();
    
    private JLabel lblFoto1;
    private JLabel lblFoto2;
    private JLabel lblFoto3;
    public String rutaImagenGuardada = ""; 

    // ---------------------------------------------------------
    // 1. CONSTRUCTOR
    // ---------------------------------------------------------
    public VistaEstudiante(String cedula) {
        initComponents();
        this.setLocationRelativeTo(null); 
        this.cedulaUsuario = cedula;
        
        // BUSCAR EL ID DEL ESTUDIANTE EN LA BASE DE DATOS
        recuperarIdEstudiante(cedula);
        
        // Título con la cédula
        this.setTitle("Sistema de Votación - Usuario: " + cedula);

        // Configurar Botones
        Btn1.addActionListener(evt -> enviarVoto(1, "LISTA A"));
        Btn2.addActionListener(evt -> enviarVoto(2, "LISTA B"));
        Btn3.addActionListener(evt -> enviarVoto(3, "LISTA C"));
        btnNulo.addActionListener(evt -> enviarVoto(0, "VOTO NULO"));

        // Cargar fotos (Asegúrate de tener las imágenes en src/resources o en la raíz)
        SwingUtilities.invokeLater(() -> {
            pintarFotoEnPanel("/listaA.png", jPanel1);
            pintarFotoEnPanel("/listaB.png", jPanel2);
            pintarFotoEnPanel("/listaC.png", jPanel3);
        });
    }

    // Método auxiliar para obtener el ID real del estudiante basado en su cédula
    private void recuperarIdEstudiante(String cedula) {
        ConexionBDD conObj = new ConexionBDD();
        Connection con = null;
        try {
            con = conObj.conectar();
            // Busca por cedula o correo, según lo que hayas guardado
            String sql = "SELECT id_estudiante FROM estudiante WHERE numero_identificacion = ? OR correo_institucional = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cedula);
            ps.setString(2, cedula);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                this.idEstudianteLogueado = rs.getInt("id_estudiante");
                System.out.println("Estudiante logueado ID: " + idEstudianteLogueado);
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se encontró tu registro de estudiante.");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error recuperando ID: " + e.getMessage());
        }
    }
    // ---------------------------------------------------------
    // 2. MÉTODOS DE LÓGICA (FUERA DEL CONSTRUCTOR)
    // ---------------------------------------------------------
    private void enviarVoto(int idLista, String nombreLista) {
        modelo.VotoModelo logica = new modelo.VotoModelo();

        // 1. BUSCAR EL PROCESO AUTOMÁTICAMENTE
        int idProcesoEncontrado = logica.obtenerProcesoActivo();

        // Si devuelve -1, significa que no hay elecciones hoy/ahora.
        if (idProcesoEncontrado == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                " No hay un proceso electoral activo en este momento.\n" +
                "Verifique las fechas de inicio y fin de la votación.");
            return; // Detenemos todo aquí
        }

        // 2. CONFIRMACIÓN (RF-14)
        int confirmacion = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "¿Confirmas tu voto por: " + nombreLista + "?\nEsta acción no se puede deshacer.",
            "Confirmación de Voto",
            javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
            
            // 3. REGISTRAR VOTO SEGURO (RF-15)
            // Aquí usamos 'idProcesoEncontrado' en lugar de poner un 1 fijo
            boolean exito = logica.registrarVotoSeguro(idProcesoEncontrado, idLista, idEstudianteLogueado);
            
            if (exito) {
                javax.swing.JOptionPane.showMessageDialog(this, " ¡Voto registrado exitosamente!");
                this.dispose(); 
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, " Error: Tal vez ya votaste anteriormente.");
            }
        }
    }
    public void cargarImagenEnPanel(JPanel panelDestino, JLabel labelDestino) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar Logo");
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Imágenes", "jpg", "png", "jpeg");
        fileChooser.setFileFilter(filtro);

        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            rutaImagenGuardada = archivo.getAbsolutePath(); 
            mostrarFotoFija(rutaImagenGuardada, panelDestino, labelDestino);
        }
    }
    public void mostrarFotoFija(String rutaRecurso, JPanel panel, JLabel label) {
        try {
            // 1. Buscamos la imagen dentro del paquete del programa (resources)
            java.net.URL url = getClass().getResource(rutaRecurso);
            
            if (url == null) {
                System.err.println(" ERROR: No se encontró la imagen: " + rutaRecurso);
                return;
            }

            // 2. Cargamos la imagen
            ImageIcon iconoOriginal = new ImageIcon(url);
            
            // 3. Calculamos tamaño (evitando que sea 0)
            int ancho = panel.getWidth() > 0 ? panel.getWidth() : 130; 
            int alto = panel.getHeight() > 0 ? panel.getHeight() : 180;

            // 4. Redimensionamos
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(imagenEscalada));
            
            // 5. Refrescamos el panel para asegurar que se vea
            panel.revalidate();
            panel.repaint();
            
            System.out.println(" Cargada: " + rutaRecurso); // Mensaje de éxito en consola

        } catch (Exception e) {
            System.out.println("Error al cargar foto: " + e.getMessage());
        }
    }

    private void pintarFotoEnPanel(String ruta, javax.swing.JPanel panel) {
        try {
            // 1. Buscar la imagen en los recursos (carpeta resources)
            java.net.URL url = getClass().getResource(ruta);
            
            if (url == null) {
                System.err.println(" Error: No se encuentra " + ruta);
                return;
            }

            // 2. Configurar el panel para que la foto lo llene todo
            panel.removeAll(); // Limpiar por si acaso
            panel.setLayout(new java.awt.BorderLayout());
            
            // 3. Crear una etiqueta nueva para la foto
            javax.swing.JLabel lblFoto = new javax.swing.JLabel();
            
            // 4. Cargar y redimensionar la imagen
            ImageIcon imagenOriginal = new ImageIcon(url);
            
            // Usamos un tamaño fijo inicial si el panel aún no se ha dibujado (evita error de tamaño 0)
            int ancho = panel.getWidth() > 0 ? panel.getWidth() : 150;
            int alto = panel.getHeight() > 0 ? panel.getHeight() : 300;
            
            Image imagenEscalada = imagenOriginal.getImage().getScaledInstance(
                    ancho, 
                    alto, 
                    Image.SCALE_SMOOTH
            );
            
            // 5. Poner la imagen en la etiqueta y la etiqueta en el panel
            lblFoto.setIcon(new ImageIcon(imagenEscalada));
            panel.add(lblFoto, java.awt.BorderLayout.CENTER);
            
            // 6. Actualizar visualmente
            panel.revalidate();
            panel.repaint();
            
        } catch (Exception e) {
            System.err.println("Error cargando imagen: " + e.getMessage());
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
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo1.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 102, 102));
        lblTitulo1.setText("Elecciones Presidenciales Instituto Superior Tecnológico 17 de Julio ");

        Btn1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn1.setText("Votar");
        Btn1.addActionListener(this::Btn1ActionPerformed);

        Btn2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn2.setText("Votar");
        Btn2.addActionListener(this::Btn2ActionPerformed);

        Btn3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Btn3.setText("Votar");
        Btn3.addActionListener(this::Btn3ActionPerformed);

        lblC.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblC.setText("Lista C");

        lblA.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblA.setText("Lista A");

        lblB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblB.setText("Lista B");

        btnNulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNulo.setForeground(new java.awt.Color(204, 0, 0));
        btnNulo.setText("Votar Nulo");
        btnNulo.addActionListener(this::btnNuloActionPerformed);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 146, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 174, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 160, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 321, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(151, Short.MAX_VALUE)
                .addComponent(lblTitulo1)
                .addGap(148, 148, 148))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(lblA)
                .addGap(261, 261, 261)
                .addComponent(lblB)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblC)
                .addGap(94, 94, 94))
            .addGroup(layout.createSequentialGroup()
                .addGap(383, 383, 383)
                .addComponent(btnNulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(146, 146, 146)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(Btn1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Btn2)
                        .addGap(182, 182, 182)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Btn3)
                        .addGap(79, 79, 79))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblA)
                    .addComponent(lblB)
                    .addComponent(lblC))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn1)
                    .addComponent(Btn2)
                    .addComponent(Btn3))
                .addGap(57, 57, 57)
                .addComponent(btnNulo)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2ActionPerformed
      enviarVoto(2, "LISTA B");
    }//GEN-LAST:event_Btn2ActionPerformed

    private void Btn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn3ActionPerformed
       // LISTA C (ID 3)
        enviarVoto(3, "LISTA C");
    }//GEN-LAST:event_Btn3ActionPerformed

    private void Btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1ActionPerformed
      enviarVoto(1, "LISTA A");
    }//GEN-LAST:event_Btn1ActionPerformed

    private void btnNuloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuloActionPerformed
        // VOTO NULO (ID 0)
        enviarVoto(0, "VOTO NULO");
    }//GEN-LAST:event_btnNuloActionPerformed

  // 4. MAIN
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            // CORRECCIÓN: Pasamos una cédula de prueba para que compile
            new VistaEstudiante("1700000000").setVisible(true);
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
    private javax.swing.JLabel lblTitulo1;
    // End of variables declaration//GEN-END:variables

}
