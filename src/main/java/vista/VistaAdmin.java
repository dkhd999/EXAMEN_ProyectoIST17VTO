package vista;

import modelo.AdminModelo;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ValidadorCedula;

public class VistaAdmin extends javax.swing.JFrame {
    javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    // 1. INSTANCIAMOS EL MODELO
    AdminModelo modelo = new AdminModelo();

    // 2. CONSTRUCTOR
    public VistaAdmin() {
        initComponents();
        cargarTablaListas();
        cargarComboReportes();
        configurarSpinners();
        cargarTablaUsuarios();
        controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
        adminCtrl.cargarTablaProcesos(tblProcesos);// Carga la tabla al abrir la ventana
    }

    // 3. MÉTODO PARA CARGAR LA TABLA (RF-09)
    public void cargarTablaListas() {
        DefaultTableModel datos = modelo.obtenerListasPendientes();
        tblListas.setModel(datos);
    }
    // 5. LÓGICA BOTÓN APROBAR
    // 5. LÓGICA BOTÓN APROBAR

 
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
    
    private void cargarTablaUsuarios() {
        try {
        modelo.AdminModelo admin = new modelo.AdminModelo();
        javax.swing.table.DefaultTableModel datos = (javax.swing.table.DefaultTableModel) admin.obtenerTodosLosEstudiantes();
        
        // 1. Asignamos los datos a la tabla
        tblUsuarios.setModel(datos);
        
        // 2. --- NUEVO: Configuramos el buscador ---
        sorter = new javax.swing.table.TableRowSorter<>(datos);
        tblUsuarios.setRowSorter(sorter);
        // ------------------------------------------
        
    } catch (Exception e) {
        System.out.println("Error al cargar la tabla: " + e);
        }
    }

    // 2. Método que SÍ limpia las cajas de texto
    private void limpiarFormularioUsuario() {
        txtIdUsuario.setText("");     // Limpia ID oculto
        txtCedula.setText("");        // Limpia Cédula
        txtNombre.setText("");        // Limpia Nombre
        txtCorreo.setText("");        // Limpia Correo
        
        // Resetea el combo box al primer item (Activo)
        if (cboEstadoUsuario.getItemCount() > 0) {
            cboEstadoUsuario.setSelectedIndex(0);
        }
        
        // Quita la selección azul de la tabla
        tblUsuarios.clearSelection();
        
        // Reactiva el botón de crear (por si estaba desactivado)
        // Asegúrate que tu botón se llame 'btnCrearUsuario'
        if (btnCrearUsuario != null) {
            btnCrearUsuario.setEnabled(true);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        btnAprobar = new javax.swing.JButton();
        btnRechazar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblListas = new javax.swing.JTable();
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
        jPanel4 = new javax.swing.JPanel();
        txtIdUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cboEstadoUsuario = new javax.swing.JComboBox<>();
        btnCrearUsuario = new javax.swing.JButton();
        btnEditarUsuario = new javax.swing.JButton();
        btnEliminarUsuario = new javax.swing.JButton();
        btnLimpiarUsuario = new javax.swing.JButton();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        btnHabilitarUsuario = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tabPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        tabPrincipal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tabPrincipal.setForeground(new java.awt.Color(51, 153, 255));
        tabPrincipal.addChangeListener(this::tabPrincipalStateChanged);

        btnAprobar.setBackground(new java.awt.Color(102, 255, 0));
        btnAprobar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAprobar.setText("Aprobar Lista");
        btnAprobar.addActionListener(this::btnAprobarActionPerformed);

        btnRechazar.setBackground(new java.awt.Color(255, 51, 51));
        btnRechazar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRechazar.setText("Rechazar Lista");
        btnRechazar.addActionListener(this::btnRechazarActionPerformed);

        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 946, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(137, 137, 137)
                        .addComponent(btnAprobar)
                        .addGap(162, 162, 162)
                        .addComponent(btnRechazar)
                        .addGap(187, 187, 187)
                        .addComponent(btnActualizar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(71, 71, 71))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAprobar)
                    .addComponent(btnRechazar)
                    .addComponent(btnActualizar))
                .addGap(61, 61, 61))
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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 51, 51));
        jLabel1.setText("HISTORIAL DE PROCESOS ELECTORALES");

        ListabtnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        ListabtnActualizar.setText("Actualizar ");
        ListabtnActualizar.addActionListener(this::ListabtnActualizarActionPerformed);

        cbxReportes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxReportes.addActionListener(this::cbxReportesActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Seleccionar el Proceso para Reporte");

        btnGenerarPDF.setBackground(new java.awt.Color(102, 204, 255));
        btnGenerarPDF.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnGenerarPDF.setText("Generar PDF");
        btnGenerarPDF.addActionListener(this::btnGenerarPDFActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 725, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(cbxReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(btnGenerarPDF)
                                .addGap(123, 123, 123))))))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(351, 351, 351)
                        .addComponent(ListabtnActualizar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                        .addGap(37, 37, 37)
                        .addComponent(btnGenerarPDF))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(ListabtnActualizar)
                .addContainerGap(22, Short.MAX_VALUE))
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

        txtIdUsuario.setEditable(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Cédula:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Nombre Completo:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Correo Institucional:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Estado:");

        cboEstadoUsuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo ", "Inactivo" }));

        btnCrearUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCrearUsuario.setText("Crear");
        btnCrearUsuario.addActionListener(this::btnCrearUsuarioActionPerformed);

        btnEditarUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEditarUsuario.setText("Editar");
        btnEditarUsuario.addActionListener(this::btnEditarUsuarioActionPerformed);

        btnEliminarUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnEliminarUsuario.setText("Inhabilitar");
        btnEliminarUsuario.addActionListener(this::btnEliminarUsuarioActionPerformed);

        btnLimpiarUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLimpiarUsuario.setText("Limpiar");
        btnLimpiarUsuario.addActionListener(this::btnLimpiarUsuarioActionPerformed);

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Cédula", "Nombre Completo", "Correo Institucional"
            }
        ));
        tblUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsuariosMouseClicked(evt);
            }
        });
        jScrollPane7.setViewportView(tblUsuarios);
        if (tblUsuarios.getColumnModel().getColumnCount() > 0) {
            tblUsuarios.getColumnModel().getColumn(0).setPreferredWidth(30);
            tblUsuarios.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblUsuarios.getColumnModel().getColumn(2).setPreferredWidth(250);
            tblUsuarios.getColumnModel().getColumn(3).setPreferredWidth(200);
        }

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Id_Usuario ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 0, 0));
        jLabel8.setText("Buscar Estudiante :");

        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscar.setText("Buscar ");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Ingrese el numero de Cédula");

        btnHabilitarUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnHabilitarUsuario.setText("Habilitar");
        btnHabilitarUsuario.addActionListener(this::btnHabilitarUsuarioActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(144, 144, 144)
                                        .addComponent(btnEditarUsuario))
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(btnCrearUsuario)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(53, 53, 53)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboEstadoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnLimpiarUsuario)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addComponent(btnEliminarUsuario)
                                .addGap(58, 58, 58)
                                .addComponent(btnHabilitarUsuario)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 625, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtBuscar))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnBuscar)
                                .addGap(83, 83, 83))))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(58, 58, 58)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel7))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar))))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(cboEstadoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(70, 70, 70)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnCrearUsuario)
                            .addComponent(btnEditarUsuario)
                            .addComponent(btnLimpiarUsuario))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEliminarUsuario)
                            .addComponent(btnHabilitarUsuario))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(110, 110, 110))))
        );

        tabPrincipal.addTab("Gestión Usuarios", jPanel4);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 1135, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPrincipal)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tabPrincipalStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_tabPrincipalStateChanged
        // Verificamos si la pestaña seleccionada es la número 1 (La segunda pestaña, porque la primera es la 0)
        if (tabPrincipal.getSelectedIndex() == 1) {

            // Llamamos al controlador para que llene la tabla
            controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
            adminCtrl.cargarTablaProcesos(tblProcesos);

            System.out.println("Tabla actualizada..."); // Solo para verificar en consola
        }
    }//GEN-LAST:event_tabPrincipalStateChanged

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

    private void cbxReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxReportesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxReportesActionPerformed

    private void ListabtnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListabtnActualizarActionPerformed
        // 1. Instanciar controlador
        controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);

        // 2. Ordenar la recarga de datos
        adminCtrl.cargarTablaProcesos(tblProcesos);

        // Debug (opcional)
        System.out.println(" Tabla de Procesos actualizada correctamente.");
    }//GEN-LAST:event_ListabtnActualizarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // 1. Instanciar el modelo
        modelo.AdminModelo admin = new modelo.AdminModelo();

        // 2. Obtener los datos frescos de la BDD
        javax.swing.table.DefaultTableModel datos = admin.obtenerListasPendientes();

        // 3. Ponerlos en la tabla visual (suponiendo que tu tabla se llama tblListas)
        tblListas.setModel(datos);

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnRechazarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRechazarActionPerformed
        int fila = tblListas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecciona una lista primero.");
            return;
        }

        int idLista = Integer.parseInt(tblListas.getValueAt(fila, 0).toString());

        // Confirmación extra por seguridad
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "¿Estás seguro de rechazar esta lista?");
        if (confirm != 0) return; // Si dice NO, cancelamos

        modelo.AdminModelo admin = new modelo.AdminModelo();
        boolean exito = admin.cambiarEstadoLista(idLista, "Rechazada"); // OJO: Verifica que tu ENUM acepte 'Rechazada'

        if (exito) {
            javax.swing.JOptionPane.showMessageDialog(this, "Lista Rechazada.");
            btnActualizarActionPerformed(null); // Refresca la tabla
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al rechazar.");
        }
    }//GEN-LAST:event_btnRechazarActionPerformed

    private void btnAprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprobarActionPerformed
        // 1. Verificar si seleccionó una fila
        int fila = tblListas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecciona una lista primero.");
            return;
        }

        // 2. Obtener el ID (está en la columna 0)
        // Convertimos el objeto a String y luego a int por seguridad
        int idLista = Integer.parseInt(tblListas.getValueAt(fila, 0).toString());

        // 3. Llamar al modelo para actualizar
        modelo.AdminModelo admin = new modelo.AdminModelo();
        boolean exito = admin.cambiarEstadoLista(idLista, "Aprobada"); // OJO: Verifica que tu ENUM acepte 'Aprobada'

        if (exito) {
            javax.swing.JOptionPane.showMessageDialog(this, "¡Lista Aprobada con éxito!");
            // 4. AUTO-ACTUALIZAR la tabla para que la lista desaparezca de "Pendientes"
            btnActualizarActionPerformed(null);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al aprobar la lista.");
        }
    }//GEN-LAST:event_btnAprobarActionPerformed

    private void tblUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsuariosMouseClicked
        int fila = tblUsuarios.getSelectedRow();
    if (fila >= 0) {
        // ... (carga los textos ID, Cédula, Nombre como antes) ...
        txtIdUsuario.setText(tblUsuarios.getValueAt(fila, 0).toString());
        txtCedula.setText(tblUsuarios.getValueAt(fila, 1).toString());
        txtNombre.setText(tblUsuarios.getValueAt(fila, 2).toString());
        txtCorreo.setText(tblUsuarios.getValueAt(fila, 3).toString());

        // LOGICA NUEVA PARA EL COMBO BOX
        // Leemos la columna 4 que dice "SÍ" o "NO"
        String estadoTexto = tblUsuarios.getValueAt(fila, 4).toString();
        
        if (estadoTexto.equals("SÍ")) {
            cboEstadoUsuario.setSelectedItem("Activo");
        } else {
            cboEstadoUsuario.setSelectedItem("Inactivo");
        }
    }
    }//GEN-LAST:event_tblUsuariosMouseClicked

    private void btnCrearUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearUsuarioActionPerformed
    // 1. Obtener los datos de las cajas de texto
    String cedula = txtCedula.getText().trim();
    String nombre = txtNombre.getText().trim();
    String correo = txtCorreo.getText().trim();
    String estado = cboEstadoUsuario.getSelectedItem().toString(); // OJO: Si usas el nuevo sistema, esto quizás ya no lo necesites mandar

    // 2. VALIDACIONES BÁSICAS (Que no estén vacíos)
    if (cedula.isEmpty() || nombre.isEmpty() || correo.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, llene todos los campos.");
        return;
    }

    // =================================================================
    // 3. AQUÍ INSERTAMOS TU CÓDIGO DE VALIDACIÓN DE CÉDULA
    // =================================================================
    // Al haber importado arriba, ya podemos llamarla directo:
    boolean esCedulaValida = ValidadorCedula.validarCedulaEcuatoriana(cedula);
    
    if (!esCedulaValida) {
        // Si es falso, mostramos error y DETENEMOS el proceso con return
        javax.swing.JOptionPane.showMessageDialog(this, 
            "La cédula ingresada NO es válida.\nPor favor verifique los 10 dígitos.", 
            "Error de Validación", 
            javax.swing.JOptionPane.ERROR_MESSAGE);
        return; 
    }
    // =================================================================

    // 4. Si pasó la validación, procedemos a guardar en BDD
    modelo.AdminModelo admin = new modelo.AdminModelo();
    
    // Aquí llamas a tu método crear (Ajusta los parámetros según tu último cambio)
    // Recuerda que 'estado' ahora se maneja automático con 'habilitado=1'
    if (admin.crearUsuario(cedula, nombre, correo, estado)) {
        javax.swing.JOptionPane.showMessageDialog(this, "Usuario creado exitosamente.");
        cargarTablaUsuarios();
        limpiarFormularioUsuario();
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Error: Es posible que la cédula o correo ya existan.");
    }
    }//GEN-LAST:event_btnCrearUsuarioActionPerformed

    private void btnEditarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarUsuarioActionPerformed
     if (txtIdUsuario.getText().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla primero.");
        return;
    }
    
    int id = Integer.parseInt(txtIdUsuario.getText());
    
    modelo.AdminModelo admin = new modelo.AdminModelo();
    boolean exito = admin.editarUsuario(
        id,
        txtCedula.getText(),
        txtNombre.getText(),
        txtCorreo.getText(),
        cboEstadoUsuario.getSelectedItem().toString()
    );

    if (exito) {
        javax.swing.JOptionPane.showMessageDialog(this, "Usuario actualizado.");
        cargarTablaUsuarios();
        limpiarFormularioUsuario();
    }
    }//GEN-LAST:event_btnEditarUsuarioActionPerformed

    private void btnEliminarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarUsuarioActionPerformed
    if (txtIdUsuario.getText().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un usuario primero.");
        return;
    }

    // Mensaje actualizado
    int confirmacion = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "¿Desea INHABILITAR a este estudiante?\nSus datos se conservarán, pero no podrá votar.",
            "Confirmar Inhabilitación",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE
    );

    if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
        int id = Integer.parseInt(txtIdUsuario.getText());
        modelo.AdminModelo admin = new modelo.AdminModelo();
        
        // Llama al método que pone habilitado = 0
        if (admin.eliminarUsuarioLogico(id)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Usuario inhabilitado correctamente.");
            cargarTablaUsuarios();
            limpiarFormularioUsuario();
        }
    }
    }//GEN-LAST:event_btnEliminarUsuarioActionPerformed

    private void btnLimpiarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarUsuarioActionPerformed
     limpiarFormularioUsuario(); // Llama al método auxiliar que te di antes
    // Reactivamos el botón de Crear por si estaba bloqueado
        btnCrearUsuario.setEnabled(true);
    }//GEN-LAST:event_btnLimpiarUsuarioActionPerformed

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
       // Obtenemos lo que el usuario escribió
    String busqueda = txtBuscar.getText();
    
    // Si no hay sorter, no hacemos nada (por seguridad)
    if (sorter == null) return;
    
    // Aplicamos el filtro (La magia de Java)
    // "(?i)" hace que no importe si escribes mayúsculas o minúsculas
    sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + busqueda));
    }//GEN-LAST:event_txtBuscarKeyReleased

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String textoBusqueda = txtBuscar.getText().trim();
    
    modelo.AdminModelo admin = new modelo.AdminModelo();
    javax.swing.table.DefaultTableModel resultados;
    
    if (textoBusqueda.isEmpty()) {
        // Si la caja está vacía, mostramos TODOS (como si reiniciáramos)
        resultados = (DefaultTableModel) admin.obtenerTodosLosEstudiantes();
    } else {
        // Si hay texto, buscamos coincidencias
        resultados = admin.buscarEstudiantesPorCriterio(textoBusqueda);
    }
    
    // Actualizamos la tabla visual
    tblUsuarios.setModel(resultados);
    
    // Limpiamos la selección anterior para evitar errores al editar
    limpiarFormularioUsuario();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnHabilitarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabilitarUsuarioActionPerformed
                                                  
    // 1. Validar selección
    if (txtIdUsuario.getText().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona un usuario inactivo de la tabla.");
        return;
    }

    // 2. Pregunta de seguridad
    int confirmacion = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "¿Desea REACTIVAR a este estudiante?\nPodrá volver a acceder al sistema.",
            "Confirmar Reactivación",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE
    );

    // 3. Ejecutar acción
    if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
        int id = Integer.parseInt(txtIdUsuario.getText());
        
        modelo.AdminModelo admin = new modelo.AdminModelo();
        boolean exito = admin.habilitarUsuario(id); // Llamamos al método nuevo

        if (exito) {
            javax.swing.JOptionPane.showMessageDialog(this, "Usuario habilitado exitosamente.");
            cargarTablaUsuarios();    // Refrescar tabla
            limpiarFormularioUsuario(); // Limpiar cajas
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al habilitar.");
        }
    }
    }//GEN-LAST:event_btnHabilitarUsuarioActionPerformed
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
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCrearUsuario;
    private javax.swing.JButton btnEditarUsuario;
    private javax.swing.JButton btnEliminarUsuario;
    private javax.swing.JButton btnGenerarPDF;
    private javax.swing.JButton btnGuardarProceso;
    private javax.swing.JButton btnHabilitarUsuario;
    private javax.swing.JButton btnLimpiarUsuario;
    private javax.swing.JButton btnRechazar;
    private javax.swing.JComboBox<String> cboEstadoUsuario;
    private javax.swing.JComboBox<String> cbxReportes;
    private com.toedter.calendar.JDateChooser dcFinPost;
    private com.toedter.calendar.JDateChooser dcFinVoto;
    private com.toedter.calendar.JDateChooser dcIniPost;
    private com.toedter.calendar.JDateChooser dcIniVoto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JSpinner jSpinner1;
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
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtIdUsuario;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextArea txtReglamento;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables

}