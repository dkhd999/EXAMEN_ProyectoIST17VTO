package vista;

import modelo.AdminModelo;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VistaAdmin extends javax.swing.JFrame {

    // 1. INSTANCIAMOS EL MODELO
    AdminModelo modelo = new AdminModelo();

    // 2. CONSTRUCTOR
    public VistaAdmin() {
        initComponents();
        cargarTablaListas();
        cargarComboReportes();
        configurarSpinners();
        controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
        adminCtrl.cargarTablaProcesos(tblProcesos);// Carga la tabla al abrir la ventana
    }

    // 3. MÉTODO PARA CARGAR LA TABLA (RF-09)
    public void cargarTablaListas() {
        DefaultTableModel datos = modelo.obtenerListasPendientes();
        tblListas.setModel(datos);
    }

    // 5. LÓGICA BOTÓN APROBAR
    private void btnAprobarActionPerformed(java.awt.event.ActionEvent evt) {
        gestionarLista("Aprobada");
    }
 
    // 7. LÓGICA COMÚN PARA GESTIONAR LISTAS
    private void gestionarLista(String nuevoEstado) {
        int fila = tblListas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una lista de la tabla");
            return;
        }

        // La columna 0 tiene el ID de la lista
        // Asegúrate de que tu modelo.obtenerListasPendientes() devuelva el ID en la columna 0
        try {
            int idLista = Integer.parseInt(tblListas.getValueAt(fila, 0).toString());

            if (modelo.cambiarEstadoLista(idLista, nuevoEstado)) {
                JOptionPane.showMessageDialog(this, "Lista " + nuevoEstado + " con éxito.");
                cargarTablaListas(); // Recargar tabla
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar estado.");
            }
        } catch (Exception e) {
            System.out.println("Error obteniendo ID de la tabla: " + e);
        }
    }
    
    // Botón Actualizar (opcional)
    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        cargarTablaListas();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblListas = new javax.swing.JTable();
        btnAprobar = new javax.swing.JButton();
        btnRechazar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblProcesos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        ListabtnActualizar = new javax.swing.JButton();
        cbxReportes = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        btnGenerarPDF = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        btnGuardarProceso = new javax.swing.JButton();
        dcIniPost = new com.toedter.calendar.JDateChooser();
        dcFinPost = new com.toedter.calendar.JDateChooser();
        dcIniVoto = new com.toedter.calendar.JDateChooser();
        dcFinVoto = new com.toedter.calendar.JDateChooser();
        txtTitulo = new javax.swing.JTextField();
        lblFinPos = new javax.swing.JLabel();
        lblIniPos = new javax.swing.JLabel();
        lblIniVo = new javax.swing.JLabel();
        lblFinVoto = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblReglamento = new javax.swing.JLabel();
        lblDesP = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtReglamento = new javax.swing.JTextArea();
        spnIniPost = new javax.swing.JSpinner();
        jSpinner1 = new javax.swing.JSpinner();
        spnFinPost = new javax.swing.JSpinner();
        spnIniVoto = new javax.swing.JSpinner();
        spnFinVoto = new javax.swing.JSpinner();
        jTabbedPane1 = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        tabPrincipal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tabPrincipal.setForeground(new java.awt.Color(51, 153, 255));
        tabPrincipal.addChangeListener(this::tabPrincipalStateChanged);

        tblListas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tblListas);

        jScrollPane4.setViewportView(jScrollPane3);

        btnAprobar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAprobar.setText("Aprobar Lista");
        btnAprobar.addActionListener(this::btnAprobarActionPerformed);

        btnRechazar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRechazar.setText("Rechazar Lista");
        btnRechazar.addActionListener(this::btnRechazarActionPerformed);

        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnActualizar.setText("Actualizar");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addComponent(btnAprobar)
                        .addGap(75, 75, 75)
                        .addComponent(btnRechazar)
                        .addGap(76, 76, 76)
                        .addComponent(btnActualizar)))
                .addContainerGap(444, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAprobar)
                    .addComponent(btnRechazar)
                    .addComponent(btnActualizar))
                .addContainerGap(165, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Gestión Listas", jPanel2);

        tblProcesos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane5.setViewportView(tblProcesos);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 51, 51));
        jLabel1.setText("HISTORIAL DE PROCESOS ELECTORALES");

        ListabtnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ListabtnActualizar.setText("Actualizar ");
        ListabtnActualizar.addActionListener(this::ListabtnActualizarActionPerformed);

        cbxReportes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxReportes.addActionListener(this::cbxReportesActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Seleccionar Proceso para Reporte");

        btnGenerarPDF.setText("Generar PDF");
        btnGenerarPDF.addActionListener(this::btnGenerarPDFActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(276, 276, 276)
                        .addComponent(ListabtnActualizar))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(64, 64, 64)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbxReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(52, 52, 52)
                                        .addComponent(btnGenerarPDF))))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(200, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(cbxReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(btnGenerarPDF))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27)
                .addComponent(ListabtnActualizar)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Listas Proceso", jPanel3);

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane1.setViewportView(txtDescripcion);

        btnGuardarProceso.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarProceso.setText("Guardar");
        btnGuardarProceso.addActionListener(this::btnGuardarProcesoActionPerformed);

        lblFinPos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFinPos.setText("Fin Postulacion");

        lblIniPos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblIniPos.setText("Iniciar Postulacion");

        lblIniVo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblIniVo.setText("Inicio Voto");

        lblFinVoto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFinVoto.setText("Fin Voto");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTitulo.setText("Título ");

        lblReglamento.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblReglamento.setText("Reglamento");

        lblDesP.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDesP.setText("Descripción del Proceso");

        txtReglamento.setColumns(20);
        txtReglamento.setRows(5);
        jScrollPane2.setViewportView(txtReglamento);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIniPos, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(lblFinPos, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(lblIniVo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblFinVoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(dcIniVoto, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(dcIniPost, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(dcFinPost, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(dcFinVoto, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(btnGuardarProceso, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(txtTitulo))
                .addGap(48, 48, 48)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spnIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1653, 1653, 1653))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(481, 481, 481)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDesP, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(487, 487, 487)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblReglamento, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 553, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(993, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 42, Short.MAX_VALUE)
                .addComponent(lblDesP)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addComponent(txtTitulo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(dcIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblIniPos)
                                        .addComponent(spnIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(22, 22, 22)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(dcFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblFinPos, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(spnFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIniVo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dcIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(dcFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(spnFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addComponent(btnGuardarProceso, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(lblReglamento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Crear Proceso", jPanel1);
        tabPrincipal.addTab("Crear Usuarios", jTabbedPane1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 1135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPrincipal)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRechazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRechazarActionPerformed
        gestionarLista("Rechazada");        
    }//GEN-LAST:event_btnRechazarActionPerformed

    private void btnGuardarProcesoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarProcesoActionPerformed
                                               
        try {
            // ... (Tus validaciones de siempre) ...

            // 1. COMBINAR FECHAS
            java.util.Date inicioPost = combinarFechaYHora(dcIniPost.getDate(), (java.util.Date) spnIniPost.getValue());
            java.util.Date finPost    = combinarFechaYHora(dcFinPost.getDate(), (java.util.Date) spnFinPost.getValue());
            // ... haz lo mismo para voto ...

            // =================================================================
            //   PRUEBA VISUAL (Agrega esto para ver si funciona)
            // =================================================================
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            
            String mensaje = "Voy a guardar esto en la Base de Datos:\n\n" +
                             "Inicio Post: " + sdf.format(inicioPost) + "\n" +
                             "Fin Post:    " + sdf.format(finPost);
                             
            int confirmacion = javax.swing.JOptionPane.showConfirmDialog(this, mensaje + "\n\n¿La hora es correcta?");
            
            if (confirmacion != 0) return; // Si dices que NO, se cancela y no guarda nada
            // =================================================================

            // 2. ENVIAR AL CONTROLADOR (Tu código normal sigue aquí)
            controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
            // ... adminCtrl.crearProceso(...)
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnGuardarProcesoActionPerformed

    private void tabPrincipalStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_tabPrincipalStateChanged
       // Verificamos si la pestaña seleccionada es la número 1 (La segunda pestaña, porque la primera es la 0)
    if (tabPrincipal.getSelectedIndex() == 1) {
        
        // Llamamos al controlador para que llene la tabla
        controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
        adminCtrl.cargarTablaProcesos(tblProcesos);
        
        System.out.println("Tabla actualizada..."); // Solo para verificar en consola
    }
    }//GEN-LAST:event_tabPrincipalStateChanged

    private void ListabtnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListabtnActualizarActionPerformed
        // 1. Llamamos al controlador
    controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
    
    // 2. Le ordenamos: "¡Llena la tabla tblProcesos con los datos de la base!"
    adminCtrl.cargarTablaProcesos(tblProcesos);
    
    // (Opcional) Un mensajito en consola para saber que funcionó
    System.out.println("Lista actualizada...");
    }//GEN-LAST:event_ListabtnActualizarActionPerformed

    private void cbxReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxReportesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxReportesActionPerformed

    private void btnGenerarPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarPDFActionPerformed
        String procesoSeleccionado = (String) cbxReportes.getSelectedItem();
        
        if (procesoSeleccionado == null || procesoSeleccionado.equals("-- Seleccione para PDF --")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un proceso primero.");
            return;
        }
        // Llamamos al controlador que acabamos de crear
        controlador.ReportePDF reporte = new controlador.ReportePDF();
        reporte.generarReporteResultados(procesoSeleccionado);

    }//GEN-LAST:event_btnGenerarPDFActionPerformed

    private void btnAprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprobarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAprobarActionPerformed
    public void cargarComboReportes() {
        // 1. Verificamos que el componente exista para evitar errores
        if (cbxReportes != null) {
            cbxReportes.removeAllItems();
            cbxReportes.addItem("-- Seleccione para PDF --");
            
            // 2. Pedimos los datos
            modelo.ProcesoModelo proModelo = new modelo.ProcesoModelo();
            java.util.ArrayList<String> procesos = proModelo.obtenerNombresProcesos();
            
            // 3. Llenamos el combo
            for (String nombre : procesos) {
                cbxReportes.addItem(nombre);
            }
        }
    }
    // Método para configurar los Spinners en formato de Hora (HH:mm)
    // Método para configurar los Spinners con SEGUNDOS (HH:mm:ss)
    private void configurarSpinners() {
        // Array con tus 4 spinners de hora
        javax.swing.JSpinner[] spinners = {spnIniPost, spnFinPost, spnIniVoto, spnFinVoto};
        
        for (javax.swing.JSpinner sp : spinners) {
            // 1. Modelo de Fecha
            // Ponemos el campo 'SECOND' para que las flechitas afecten a los segundos si el cursor está ahí
            javax.swing.SpinnerDateModel model = new javax.swing.SpinnerDateModel();
            model.setCalendarField(java.util.Calendar.SECOND); 
            sp.setModel(model);
            
            // 2. Editor con formato HORA:MINUTO:SEGUNDO
            javax.swing.JSpinner.DateEditor editor = new javax.swing.JSpinner.DateEditor(sp, "HH:mm:ss");
            sp.setEditor(editor);
            
            // 3. Fijar una hora inicial (ej: 12:00:00) para que no salga vacio
            java.util.Date date = new java.util.Date();
            date.setHours(12); date.setMinutes(0); date.setSeconds(0);
            sp.setValue(date);
        }
    }
    
    // Método auxiliar para JUNTAR la Fecha del Calendar con la Hora del Spinner
    private java.util.Date combinarFechaYHora(java.util.Date fechaSoloDia, java.util.Date horaSoloTiempo) {
        if (fechaSoloDia == null || horaSoloTiempo == null) return null;
        
        // 1. Calendario para la FECHA (sacada del JDateChooser)
        java.util.Calendar calFecha = java.util.Calendar.getInstance();
        calFecha.setTime(fechaSoloDia);
        
        // 2. Calendario para la HORA (sacada del JSpinner)
        java.util.Calendar calHora = java.util.Calendar.getInstance();
        calHora.setTime(horaSoloTiempo);
        
        // 3. INYECTAR la hora, minuto y segundo en la fecha
        calFecha.set(java.util.Calendar.HOUR_OF_DAY, calHora.get(java.util.Calendar.HOUR_OF_DAY));
        calFecha.set(java.util.Calendar.MINUTE,      calHora.get(java.util.Calendar.MINUTE));
        calFecha.set(java.util.Calendar.SECOND,      calHora.get(java.util.Calendar.SECOND)); // <--- ¡Aquí entran los segundos!
        
        // Limpiamos milisegundos para ser prolijos
        calFecha.set(java.util.Calendar.MILLISECOND, 0);
        
        return calFecha.getTime();
    }
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VistaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaAdmin().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ListabtnActualizar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAprobar;
    private javax.swing.JButton btnGenerarPDF;
    private javax.swing.JButton btnGuardarProceso;
    private javax.swing.JButton btnRechazar;
    private javax.swing.JComboBox<String> cbxReportes;
    private com.toedter.calendar.JDateChooser dcFinPost;
    private com.toedter.calendar.JDateChooser dcFinVoto;
    private com.toedter.calendar.JDateChooser dcIniPost;
    private com.toedter.calendar.JDateChooser dcIniVoto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblDesP;
    private javax.swing.JLabel lblFinPos;
    private javax.swing.JLabel lblFinVoto;
    private javax.swing.JLabel lblIniPos;
    private javax.swing.JLabel lblIniVo;
    private javax.swing.JLabel lblReglamento;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JSpinner spnFinPost;
    private javax.swing.JSpinner spnFinVoto;
    private javax.swing.JSpinner spnIniPost;
    private javax.swing.JSpinner spnIniVoto;
    private javax.swing.JTabbedPane tabPrincipal;
    private javax.swing.JTable tblListas;
    private javax.swing.JTable tblProcesos;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextArea txtReglamento;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}