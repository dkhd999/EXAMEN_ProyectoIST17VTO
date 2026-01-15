package vista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.AdminModelo;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ConexionBDD;
import modelo.ValidadorCedula;
import modelo.ListaModelo;

public class VistaAdmin extends javax.swing.JFrame {
    javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    // 1. INSTANCIAMOS EL MODELO
    AdminModelo modelo = new AdminModelo();
    modelo.ConexionBDD objetoConexion = new modelo.ConexionBDD();
    Connection cn = objetoConexion.conectar();

    // 2. CONSTRUCTOR
    public VistaAdmin() {
        initComponents();
        cargarTablaListas();
        cargarComboReportes();
        configurarSpinners();
        cargarTablaUsuarios();
        cargarComboProcesos();
        controlador.AdminControlador adminCtrl = new controlador.AdminControlador(this);
        adminCtrl.cargarTablaProcesos(tblProcesos);// Carga la tabla al abrir la ventana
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
        
        tblUsuarios.setModel(datos);
        
        sorter = new javax.swing.table.TableRowSorter<>(datos);
        tblUsuarios.setRowSorter(sorter);
        
    } catch (Exception e) { // <--- Asegúrate que el try cierre aquí antes del catch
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
    
    private void cargarComboProcesos() {
    /// 1. Usamos DefaultComboBoxModel para que acepte objetos, no solo Strings
    javax.swing.DefaultComboBoxModel modeloCombo = (javax.swing.DefaultComboBoxModel) cboProcesos.getModel();
    
    // 2. Limpiamos
    modeloCombo.removeAllElements();
    
    // 3. Traemos los datos (Activos e Inactivos)
    modelo.ConvocatoriaModelo modeloDatos = new modelo.ConvocatoriaModelo();
    java.util.ArrayList<modelo.ProcesoCombo> lista = modeloDatos.obtenerTodosLosProcesos();
    
    // 4. Llenamos
    for (modelo.ProcesoCombo item : lista) {
        modeloCombo.addElement(item);
    }
}
    // 1. MÉTODO PARA GUARDAR LA LISTA (INSERT)
    public boolean registrarLista(String nombre, String letra, String plan, String cedulaEstudiante) {
        // Primero buscamos el ID del estudiante usando su cédula
        // (Asumimos que tienes un método para sacar el ID del proceso activo, aquí pondré 1 por defecto)
        
        String sql = "INSERT INTO listas (nombre_lista, letra_asignada, descripcion, id_proceso, id_candidato_presidente) " +
                     "VALUES (?, ?, ?, (SELECT id_proceso FROM procesoelectoral WHERE estado = 'Activo' LIMIT 1), " +
                     "(SELECT id_estudiante FROM estudiante WHERE numero_identificacion = ?))";

        modelo.ConexionBDD con = new modelo.ConexionBDD();
        try (Connection c = con.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, letra);
            ps.setString(3, plan);
            ps.setString(4, cedulaEstudiante);

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al registrar lista: " + e);
            return false;
        }
    }

    public void cargarTablaListas() {
    modelo.ListaModelo modeloLista = new modelo.ListaModelo();
    javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel();
    
    // --- DEFINIR COLUMNAS (El orden importa para el botón) ---
    modeloTabla.addColumn("ID");             // Columna 0 (Oculta)
    modeloTabla.addColumn("Nombre Lista");   // Columna 1
    modeloTabla.addColumn("Letra");          // Columna 2
    modeloTabla.addColumn("Candidato");      // Columna 3
    modeloTabla.addColumn("Cédula");         // Columna 4
    modeloTabla.addColumn("Correo");         // Columna 5
    modeloTabla.addColumn("Estado");         // Columna 6
    modeloTabla.addColumn("Plan de Trabajo");// Columna 7

    try {
        java.sql.ResultSet rs = modeloLista.obtenerListasParaTabla();
        
        while (rs != null && rs.next()) {
            String[] fila = new String[8]; 
            
            // --- LLENAR DATOS ---
            fila[0] = rs.getString("id_lista");      // <--- EL DATO QUE NECESITA EL BOTÓN
            fila[1] = rs.getString("nombre_lista");
            fila[2] = rs.getString("letra_asignada");
            
            // Lógica para evitar NULLs del JOIN
            String nombreEst = rs.getString("nombres");
            fila[3] = (nombreEst != null) ? nombreEst : "Sin Asignar";

            fila[4] = (rs.getString("numero_identificacion") != null) ? rs.getString("numero_identificacion") : "---";
            fila[5] = (rs.getString("correo_institucional") != null) ? rs.getString("correo_institucional") : "---";
            
            fila[6] = rs.getString("estado_lista"); 
            fila[7] = rs.getString("plan_trabajo");
            
            modeloTabla.addRow(fila);
        }
        
        tblListas.setModel(modeloTabla);
        
        // --- TRUCO: OCULTAR LA COLUMNA ID (Columna 0) ---
        // El dato sigue ahí para el botón, pero el usuario no lo ve.
        tblListas.getColumnModel().getColumn(0).setMinWidth(0);
        tblListas.getColumnModel().getColumn(0).setMaxWidth(0);
        tblListas.getColumnModel().getColumn(0).setWidth(0);
        
    } catch (Exception e) {
        System.out.println("Error cargando tabla: " + e.getMessage());
    }
}

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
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
        btnFinalizarProceso = new javax.swing.JButton();
        btnReactivar = new javax.swing.JButton();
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
        spnFinPost = new javax.swing.JSpinner();
        spnIniVoto = new javax.swing.JSpinner();
        spnFinVoto = new javax.swing.JSpinner();
        btnActualizarFechas = new javax.swing.JButton();
        cboProcesos = new javax.swing.JComboBox<>();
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
        jLabel12 = new javax.swing.JLabel();
        password = new javax.swing.JPasswordField();
        jPanel5 = new javax.swing.JPanel();
        lblNombreLista = new javax.swing.JLabel();
        txtNombreLista = new javax.swing.JTextField();
        comboBoxLetra = new javax.swing.JComboBox<>();
        btnRegistrarLista = new javax.swing.JButton();
        LblPlanTrabajo = new javax.swing.JLabel();
        LblLetra = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtAreaPlan = new javax.swing.JTextArea();
        LblBusquedaEs = new javax.swing.JLabel();
        txtBusquedaEst = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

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
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 946, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(btnAprobar)
                        .addGap(170, 170, 170)
                        .addComponent(btnRechazar)
                        .addGap(187, 187, 187)
                        .addComponent(btnActualizar)))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 479, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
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

        btnFinalizarProceso.setBackground(new java.awt.Color(255, 153, 153));
        btnFinalizarProceso.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnFinalizarProceso.setText("Finalizar Proceso");
        btnFinalizarProceso.addActionListener(this::btnFinalizarProcesoActionPerformed);

        btnReactivar.setBackground(new java.awt.Color(102, 255, 102));
        btnReactivar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnReactivar.setText("Reactivar (Pruebas)");
        btnReactivar.addActionListener(this::btnReactivarActionPerformed);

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
                        .addGap(108, 108, 108)
                        .addComponent(ListabtnActualizar)
                        .addGap(61, 61, 61)
                        .addComponent(btnFinalizarProceso)
                        .addGap(73, 73, 73)
                        .addComponent(btnReactivar)))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ListabtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFinalizarProceso)
                    .addComponent(btnReactivar))
                .addContainerGap(28, Short.MAX_VALUE))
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

        spnIniPost.setModel(new javax.swing.SpinnerDateModel());
        spnIniPost.setEditor(new javax.swing.JSpinner.DateEditor(spnIniPost, "HH:mm:ss"));

        spnFinPost.setModel(new javax.swing.SpinnerDateModel());
        spnFinPost.setEditor(new javax.swing.JSpinner.DateEditor(spnFinPost, "HH:mm:ss"));

        spnIniVoto.setModel(new javax.swing.SpinnerDateModel());
        spnIniVoto.setEditor(new javax.swing.JSpinner.DateEditor(spnIniVoto, "HH:mm:ss"));

        spnFinVoto.setModel(new javax.swing.SpinnerDateModel());
        spnFinVoto.setEditor(new javax.swing.JSpinner.DateEditor(spnFinVoto, "HH:mm:ss"));

        btnActualizarFechas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnActualizarFechas.setText("Actualizar fechas");
        btnActualizarFechas.addActionListener(this::btnActualizarFechasActionPerformed);

        cboProcesos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboProcesos.addActionListener(this::cboProcesosActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIniPos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(lblFinPos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblIniVo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblFinVoto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(226, 226, 226))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(btnActualizarFechas, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cboProcesos, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(dcFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(spnFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(dcIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(spnIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                            .addComponent(dcFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(spnFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                            .addComponent(dcIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(54, 54, 54)
                                            .addComponent(spnIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGap(268, 268, 268)
                                .addComponent(btnGuardarProceso, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 553, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1183, 1183, 1183))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(585, 585, 585)
                        .addComponent(lblDesP, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(580, 580, 580)
                        .addComponent(lblReglamento, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 13, Short.MAX_VALUE)
                .addComponent(lblDesP)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblTitulo)
                                .addGap(20, 20, 20))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIniPos)
                            .addComponent(dcIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnIniPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFinPos, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dcFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnFinPost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(spnIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(dcIniVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblIniVo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dcFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnFinVoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(54, 54, 54)
                        .addComponent(btnGuardarProceso, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(lblReglamento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(113, 113, 113)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnActualizarFechas, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboProcesos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(61, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Crear Proceso", jPanel1);

        txtIdUsuario.setEditable(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Cédula:");

        txtCedula.addActionListener(this::txtCedulaActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Nombre Completo:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Contraseña:");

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

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Correo Institucional:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnCrearUsuario)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(66, 66, 66)
                                .addComponent(btnEditarUsuario)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                        .addComponent(btnLimpiarUsuario)
                        .addGap(41, 41, 41))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(62, 62, 62)
                                .addComponent(btnEliminarUsuario)
                                .addGap(78, 78, 78)
                                .addComponent(btnHabilitarUsuario))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(82, 82, 82)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(password)
                                    .addComponent(txtCorreo)
                                    .addComponent(cboEstadoUsuario, 0, 173, Short.MAX_VALUE)
                                    .addComponent(txtNombre)
                                    .addComponent(txtCedula)
                                    .addComponent(txtIdUsuario))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1, Short.MAX_VALUE)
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
                        .addGap(83, 83, 83))))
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
                            .addComponent(jLabel7)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar)
                            .addComponent(txtIdUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(28, 28, 28)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(cboEstadoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(52, 52, 52)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnLimpiarUsuario)
                            .addComponent(btnEditarUsuario)
                            .addComponent(btnCrearUsuario))
                        .addGap(50, 50, 50)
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

        lblNombreLista.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNombreLista.setForeground(new java.awt.Color(255, 0, 0));
        lblNombreLista.setText("Nombre de la Lista:");

        comboBoxLetra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C" }));
        comboBoxLetra.addActionListener(this::comboBoxLetraActionPerformed);

        btnRegistrarLista.setBackground(new java.awt.Color(102, 255, 51));
        btnRegistrarLista.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRegistrarLista.setText("Registrar Lista");
        btnRegistrarLista.addActionListener(this::btnRegistrarListaActionPerformed);

        LblPlanTrabajo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        LblPlanTrabajo.setText("Plan de trabajo ");

        LblLetra.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        LblLetra.setText("Letra Asignada:");

        txtAreaPlan.setColumns(20);
        txtAreaPlan.setRows(5);
        jScrollPane4.setViewportView(txtAreaPlan);

        LblBusquedaEs.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        LblBusquedaEs.setForeground(new java.awt.Color(255, 51, 51));
        LblBusquedaEs.setText("Buscar Estudiante");

        txtBusquedaEst.addActionListener(this::txtBusquedaEstActionPerformed);

        jLabel10.setText("Ingrese la Cédula ");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("(Recomendación puede enviar un link de todo el plan de trabajo)");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(192, 192, 192)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblPlanTrabajo, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 574, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addComponent(LblLetra, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(comboBoxLetra, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addComponent(lblNombreLista, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtNombreLista, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addComponent(LblBusquedaEs, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(46, 46, 46)
                                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtBusquedaEst, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(36, 36, 36)))))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel11))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(425, 425, 425)
                        .addComponent(btnRegistrarLista)))
                .addContainerGap(367, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblBusquedaEs)
                    .addComponent(txtBusquedaEst, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreLista)
                    .addComponent(txtNombreLista, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblLetra)
                    .addComponent(comboBoxLetra, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(76, 76, 76)
                .addComponent(LblPlanTrabajo)
                .addGap(12, 12, 12)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(btnRegistrarLista)
                .addContainerGap(75, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Crear Listas", jPanel5);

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

      // 1. Obtener textos
    String titulo = txtTitulo.getText().trim();
    String descripcion = txtDescripcion.getText().trim(); // JTextArea de descripción
    String reglamento = txtReglamento.getText().trim();   // JTextArea de reglamento
    
    // 2. Validar que no estén vacíos
    if (titulo.isEmpty() || descripcion.isEmpty() || reglamento.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor llene el Título, Descripción y Reglamento.");
        return;
    }
    
    // 3. Validar fechas (Que no sean nulas)
    if (dcIniPost.getDate() == null || dcFinPost.getDate() == null || 
        dcIniVoto.getDate() == null || dcFinVoto.getDate() == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Seleccione todas las fechas del calendario.");
        return;
    }

    try {
        // 4. Combinar Fecha + Hora (Usando tu método auxiliar)
        java.sql.Timestamp tsIniPost = combinarFechaHora(dcIniPost.getDate(), spnIniPost.getValue());
        java.sql.Timestamp tsFinPost = combinarFechaHora(dcFinPost.getDate(), spnFinPost.getValue());
        java.sql.Timestamp tsIniVoto = combinarFechaHora(dcIniVoto.getDate(), spnIniVoto.getValue());
        java.sql.Timestamp tsFinVoto = combinarFechaHora(dcFinVoto.getDate(), spnFinVoto.getValue());

        // 5. ID DEL CREADOR
        // IMPORTANTE: Aquí deberías poner el ID del admin logueado. 
        // Por ahora pongo '1' fijo para que funcione.
        int idCreador = 1; 

        // 6. Guardar en BD
        modelo.ConvocatoriaModelo modelo = new modelo.ConvocatoriaModelo();
        
        if (modelo.crearProceso(titulo, descripcion, reglamento, tsIniPost, tsFinPost, tsIniVoto, tsFinVoto, idCreador)) {
            javax.swing.JOptionPane.showMessageDialog(this, "¡Proceso Electoral Creado Exitosamente!");
            
            // Limpiar campos
            txtTitulo.setText("");
            txtDescripcion.setText("");
            txtReglamento.setText("");
            // Si quieres refrescar el ComboBox de la otra pestaña, llámalo aquí:
            cargarComboProcesos(); 
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar en la base de datos.");
        }

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error en fechas: " + e.getMessage());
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
    // 1. Verificar selección
    int fila = tblListas.getSelectedRow(); 
    if (fila < 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selecciona una lista primero.");
        return;
    }

    // 2. PREGUNTA EN ESPAÑOL (SÍ / NO)
    Object[] botones = {"SÍ", "NO"};
    
    int confirmacion = javax.swing.JOptionPane.showOptionDialog(this,
            "¿Está seguro de RECHAZAR esta lista?",
            "Confirmar Rechazo",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE,
            null, 
            botones, 
            botones[0]);

    // 3. Si dijo "SÍ" (Opción 0), entonces pedimos el motivo
    if (confirmacion == 0) {
        
        String motivo = javax.swing.JOptionPane.showInputDialog(this, 
                "Escriba la razón del rechazo:", 
                "Motivo Obligatorio", 
                javax.swing.JOptionPane.PLAIN_MESSAGE);

        // Validamos que haya escrito algo
        if (motivo != null && !motivo.trim().isEmpty()) {
            
            // Obtenemos ID (columna 0)
            int idLista = Integer.parseInt(tblListas.getValueAt(fila, 0).toString());
            
            modelo.ListaModelo modeloLista = new modelo.ListaModelo();
            
            if (modeloLista.rechazarLista(idLista, motivo)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Lista rechazada correctamente.");
                cargarTablaListas(); // <--- IMPORTANTE: Este método refresca la tabla
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar en base de datos.");
            }
            
        } else if (motivo != null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe escribir un motivo para continuar.");
        }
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
    // 1. Obtener datos
    String cedula = txtCedula.getText().trim();
    String nombre = txtNombre.getText().trim();
    String correo = txtCorreo.getText().trim();
    
    // Obtenemos la contraseña
    String passTexto = new String(password.getPassword()); 

    // 2. Validar vacíos
    if (cedula.isEmpty() || nombre.isEmpty() || correo.isEmpty() || passTexto.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, llene todos los campos y la contraseña.");
        return;
    }

    // 3. VALIDAR CÉDULA (CORREGIDO: Sin 'modelo.' al principio)
    // Asegúrate de tener arriba: import modelo.ValidadorCedula;
    if (!ValidadorCedula.validarCedulaEcuatoriana(cedula)) {
        javax.swing.JOptionPane.showMessageDialog(this, "Cédula Incorrecta. Verifique los dígitos.");
        return; 
    }

    // 4. Guardar
    modelo.AdminModelo admin = new modelo.AdminModelo();
    
    if (admin.crearUsuario(cedula, nombre, correo, passTexto)) {
        javax.swing.JOptionPane.showMessageDialog(this, "Usuario creado exitosamente.");
        cargarTablaUsuarios();
        
        // Limpiar
        txtCedula.setText("");
        txtNombre.setText("");
        txtCorreo.setText("");
        password.setText(""); 
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar (posible cédula o correo duplicado).");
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

    // 1. Definimos los textos de los botones en Español
    Object[] opciones = {"SI", "NO"};

    // 2. Usamos showOptionDialog en lugar de showConfirmDialog
    int confirmacion = javax.swing.JOptionPane.showOptionDialog(
            this,
            "¿Desea INHABILITAR a este estudiante?\nSus datos se conservarán, pero no podrá votar.", // Mensaje
            "Confirmar Inhabilitación", // Título
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE,
            null,    // Icono (null para usar el default)
            opciones, // <--- AQUÍ PASAMOS TU ARREGLO CON "SI" Y "NO"
            opciones[0] // El botón seleccionado por defecto ("SI")
    );
    
    // 3. Verificamos si seleccionó la opción 0 (que corresponde a "SI")
    if (confirmacion == 0) {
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

    // 2. Definimos los botones en Español
    Object[] opciones = {"SÍ", "NO"};

    // 3. Usamos showOptionDialog (Igual que en el botón eliminar)
    int confirmacion = javax.swing.JOptionPane.showOptionDialog(
            this, 
            "¿Desea REACTIVAR a este estudiante?\nPodrá volver a acceder al sistema.",
            "Confirmar Reactivación",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE,
            null,        // Icono default
            opciones,    // <--- Pasamos el arreglo "opciones"
            opciones[0]  // Selección por defecto ("SÍ")
    );

    // 4. Verificamos si eligió la opción 0 ("SÍ")
    if (confirmacion == 0) {
        int id = Integer.parseInt(txtIdUsuario.getText());
        
        modelo.AdminModelo admin = new modelo.AdminModelo();
        boolean exito = admin.habilitarUsuario(id); 

        if (exito) {
            javax.swing.JOptionPane.showMessageDialog(this, "Usuario habilitado exitosamente.");
            cargarTablaUsuarios();    // Refrescar tabla
            limpiarFormularioUsuario(); // Limpiar cajas
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al habilitar.");
        }
    }
    }//GEN-LAST:event_btnHabilitarUsuarioActionPerformed

    private void txtCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCedulaActionPerformed

    private void btnRegistrarListaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarListaActionPerformed
    // 1. Obtener datos de las cajas de texto
    String cedula = txtBusquedaEst.getText(); // Ajusta el nombre de tu variable
    String nombreLista = txtNombreLista.getText();
    String letra = comboBoxLetra.getSelectedItem().toString();
    String plan = txtAreaPlan.getText();

    if(cedula.isEmpty() || nombreLista.isEmpty()){
         javax.swing.JOptionPane.showMessageDialog(this, "Complete todos los campos");
         return;
    }

    // 2. Guardar en Base de Datos
    modelo.ListaModelo modelo = new modelo.ListaModelo();
    boolean exito = modelo.registrarLista(nombreLista, letra, plan, cedula);

    if (exito) {
        javax.swing.JOptionPane.showMessageDialog(this, "¡Lista Registrada con Éxito!");
        
        // LIMPIAR CAMPOS
        txtBusquedaEst.setText("");
        txtNombreLista.setText("");
        txtAreaPlan.setText("");

        // -----------------------------------------------------------
        // 3. ¡AQUÍ ESTÁ LA MAGIA! - REFRESCAR LA OTRA PESTAÑA
        // -----------------------------------------------------------
        cargarTablaListas(); 
        
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al registrar. Verifique que la cédula exista.");
    }
    }//GEN-LAST:event_btnRegistrarListaActionPerformed

    private void btnActualizarFechasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarFechasActionPerformed
    // 1. VALIDACIÓN
    if (cboProcesos.getSelectedIndex() == -1 || cboProcesos.getSelectedItem() == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, seleccione un proceso.");
        return;
    }

    try {
        // --- CORRECCIÓN AQUÍ: Usamos ProcesoCombo, que es lo que dice tu error ---
        modelo.ProcesoCombo procesoSeleccionado = (modelo.ProcesoCombo) cboProcesos.getSelectedItem();
        int idProceso = procesoSeleccionado.getId(); 

        // 2. OBTENER FECHAS Y HORAS
        // Asegúrate de usar los nombres de TUS variables (jSpinner1, etc.)
        java.sql.Timestamp fechaInicioPost = combinarFechaHora(dcIniPost.getDate(), spnIniPost.getValue());
        java.sql.Timestamp fechaFinPost    = combinarFechaHora(dcFinPost.getDate(), spnFinPost.getValue());
        java.sql.Timestamp fechaInicioVoto = combinarFechaHora(dcIniVoto.getDate(), spnIniVoto.getValue());
        java.sql.Timestamp fechaFinVoto    = combinarFechaHora(dcFinVoto.getDate(), spnFinVoto.getValue());

        // 3. ACTUALIZAR EN BASE DE DATOS
        modelo.ConexionBDD objetoConexion = new modelo.ConexionBDD();
        // CORRECCIÓN SQL: Asegúrate de que la tabla se llama 'procesoelectoral'
        String sql = "UPDATE procesoelectoral SET " +
                     "fecha_inicio_postulacion = ?, " +
                     "fecha_fin_postulacion = ?, " +
                     "fecha_inicio_votacion = ?, " +
                     "fecha_fin_votacion = ? " +
                     "WHERE id_proceso = ?";

        java.sql.Connection cn = objetoConexion.conectar();
        java.sql.PreparedStatement pst = cn.prepareStatement(sql);

        pst.setTimestamp(1, fechaInicioPost);
        pst.setTimestamp(2, fechaFinPost);
        pst.setTimestamp(3, fechaInicioVoto);
        pst.setTimestamp(4, fechaFinVoto);
        pst.setInt(5, idProceso);

        int resultado = pst.executeUpdate();

        if (resultado > 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "¡Fechas actualizadas correctamente!");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "No se pudo actualizar.");
        }
        
        cn.close();

    } catch (ClassCastException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error de tipo de dato: " + e.getMessage());
    } catch (Exception e) {
        System.out.println("Error: " + e);
        javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btnActualizarFechasActionPerformed
    private java.sql.Timestamp combinarFechaHora(java.util.Date fecha, Object horaSpinner) {
    if (fecha == null) return null;
    
    java.util.Calendar calFecha = java.util.Calendar.getInstance();
    calFecha.setTime(fecha); // Pone el día/mes/año del JDateChooser
    
    // Verificamos que el spinner tenga una fecha válida
    if (horaSpinner instanceof java.util.Date) {
        java.util.Date horaDate = (java.util.Date) horaSpinner;
        java.util.Calendar calHora = java.util.Calendar.getInstance();
        calHora.setTime(horaDate); // Pone la hora/min/seg del Spinner

        // Mezclamos
        calFecha.set(java.util.Calendar.HOUR_OF_DAY, calHora.get(java.util.Calendar.HOUR_OF_DAY));
        calFecha.set(java.util.Calendar.MINUTE, calHora.get(java.util.Calendar.MINUTE));
        calFecha.set(java.util.Calendar.SECOND, 0);
        calFecha.set(java.util.Calendar.MILLISECOND, 0);
    }
    
    return new java.sql.Timestamp(calFecha.getTimeInMillis());
}
    private void cboProcesosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProcesosActionPerformed
    // Si no hay nada seleccionado, no hacemos nada
    if (cboProcesos.getSelectedItem() == null) return;

    try {
        // 1. Convertimos la selección a nuestro objeto
        modelo.ProcesoCombo item = (modelo.ProcesoCombo) cboProcesos.getSelectedItem();
        int idSeleccionado = item.getId(); // Obtenemos el ID oculto

        // 2. Buscamos las fechas en la BD
        modelo.ConvocatoriaModelo modelo = new modelo.ConvocatoriaModelo();
        java.sql.ResultSet rs = modelo.obtenerFechasPorId(idSeleccionado);

        if (rs != null && rs.next()) {
            // 3. Llenamos los Calendarios (DateChooser)
            dcIniPost.setDate(rs.getTimestamp("fecha_inicio_postulacion"));
            dcFinPost.setDate(rs.getTimestamp("fecha_fin_postulacion"));
            dcIniVoto.setDate(rs.getTimestamp("fecha_inicio_votacion"));
            dcFinVoto.setDate(rs.getTimestamp("fecha_fin_votacion"));

            // 4. Llenamos las Horas (Spinners)
            spnIniPost.setValue(rs.getTimestamp("fecha_inicio_postulacion"));
            spnFinPost.setValue(rs.getTimestamp("fecha_fin_postulacion"));
            spnIniVoto.setValue(rs.getTimestamp("fecha_inicio_votacion"));
            spnFinVoto.setValue(rs.getTimestamp("fecha_fin_votacion"));
            
            rs.getStatement().getConnection().close();
        }
    } catch (Exception e) {
        System.out.println("Error al seleccionar del combo: " + e);
    }
    }//GEN-LAST:event_cboProcesosActionPerformed

    private void comboBoxLetraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxLetraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboBoxLetraActionPerformed

    private void txtBusquedaEstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBusquedaEstActionPerformed
     // 1. Obtener la cédula
    String cedula = txtBusquedaEst.getText().trim();

    if (cedula.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor ingrese una cédula.");
        return;
    }

    // 2. Definir variables de conexión y consulta
    Connection cn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    try {
        // Usamos el objeto que ya declaraste arriba en tu clase: objetoConexion
        cn = objetoConexion.conectar(); 
        
        // Consultamos la tabla 'estudiante'
        // Verificamos cédula Y que el estado sea 'Activo'
        String sql = "SELECT * FROM estudiante WHERE numero_identificacion = ? AND estado = 'Activo'";
        
        pst = cn.prepareStatement(sql);
        pst.setString(1, cedula);
        
        rs = pst.executeQuery();

        if (rs.next()) {
            // --- ESTUDIANTE ENCONTRADO ---
            String nombre = rs.getString("nombres"); // Columna 'nombres' de tu tabla
            JOptionPane.showMessageDialog(null, "Estudiante Verificado: " + nombre);
            
            // Opcional: Bloquear el campo para que no lo cambien después de validar
            // txtBusquedaEst.setEditable(false);

        } else {
            // --- NO ENCONTRADO O INACTIVO ---
            JOptionPane.showMessageDialog(null, "Cédula no registrada o estudiante inactivo.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
            txtBusquedaEst.setText("");
            txtBusquedaEst.requestFocus();
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
    } finally {
        // 3. Cerrar conexiones para evitar problemas de rendimiento
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (cn != null) cn.close();
        } catch (SQLException ex) {
            System.err.println("Error al cerrar recursos: " + ex.getMessage());
        }
    }
    }//GEN-LAST:event_txtBusquedaEstActionPerformed

    private void btnFinalizarProcesoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarProcesoActionPerformed
    // 1. Verificar que se haya seleccionado una fila
    int filaSeleccionada = tblProcesos.getSelectedRow(); 
    
    if (filaSeleccionada == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona un proceso de la lista para finalizarlo.");
        return;
    }

    // 2. Definir botones en Español
    Object[] opciones = {"SÍ", "NO"};

    // 3. Usar showOptionDialog para personalizar los botones
    int confirmacion = javax.swing.JOptionPane.showOptionDialog(
            this, 
            "¿Estás seguro de que deseas FINALIZAR este proceso electoral?\nLos estudiantes ya no podrán verlo ni votar.",
            "Confirmar Finalización",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE, // Icono de advertencia
            null,
            opciones,   // Tu arreglo de botones
            opciones[0] // Selección por defecto ("SÍ")
    );

    // 4. Verificar si eligió "SÍ" (índice 0)
    if (confirmacion == 0) {
        
        try {
            // Obtener el ID del proceso de la columna 0
            String idProceso = tblProcesos.getValueAt(filaSeleccionada, 0).toString();
            
            // Preparar la consulta SQL
            String sql = "UPDATE procesoelectoral SET estado = 'Finalizado' WHERE id_proceso = ?";
            
            // Asegúrate que 'cn' sea tu variable de conexión activa
            java.sql.PreparedStatement pst = cn.prepareStatement(sql); 
            pst.setInt(1, Integer.parseInt(idProceso));
            
            int resultado = pst.executeUpdate();
            
            if (resultado > 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "El proceso ha sido finalizado exitosamente.");
                
                // 5. Actualizar la tabla
                tblProcesos(); // <--- CORREGIDO (Antes tenías tblProcesos(); que es la tabla, no el método)
            }
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al finalizar el proceso: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_btnFinalizarProcesoActionPerformed

    private void btnReactivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReactivarActionPerformed
     // 1. Validar selección
    int filaSeleccionada = tblProcesos.getSelectedRow();
    
    if (filaSeleccionada == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selecciona un proceso para reactivar.");
        return;
    }

    // 2. Obtener ID (asumiendo columna 0)
    String idProceso = tblProcesos.getValueAt(filaSeleccionada, 0).toString();
    
    // 3. Definir botones en Español
    Object[] opciones = {"SÍ", "NO"};

    // 4. Confirmación con botones personalizados
    int confirmacion = javax.swing.JOptionPane.showOptionDialog(
            this, 
            "¿Deseas REACTIVAR este proceso para pruebas?\n" +
            "Se extenderá la fecha de votación por 24 horas automáticamente.",
            "Modo Pruebas",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,   // <--- Tu arreglo "SÍ", "NO"
            opciones[0] // Selección por defecto ("SÍ")
    );

    // 5. Verificar si eligió "SÍ" (índice 0)
    if (confirmacion == 0) {
        try {
            // SQL: Ponemos 'Activo' y sumamos 1 día a la fecha actual
            String sql = "UPDATE procesoelectoral " +
                         "SET estado = 'Activo', " +
                         "    fecha_fin_votacion = DATE_ADD(NOW(), INTERVAL 1 DAY) " + 
                         "WHERE id_proceso = ?";
            
            java.sql.PreparedStatement pst = cn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(idProceso));
            
            int resultado = pst.executeUpdate();
            
            if (resultado > 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Proceso reactivado y extendido por 24 horas.");
                
                // 6. Actualizar la tabla visual
                tblProcesos(); // <--- CORREGIDO (tblProcesos es la tabla, cargarTabla... es el método)
            }
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al reactivar: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_btnReactivarActionPerformed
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
    private javax.swing.JLabel LblBusquedaEs;
    private javax.swing.JLabel LblLetra;
    private javax.swing.JLabel LblPlanTrabajo;
    private javax.swing.JButton ListabtnActualizar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnActualizarFechas;
    private javax.swing.JButton btnAprobar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCrearUsuario;
    private javax.swing.JButton btnEditarUsuario;
    private javax.swing.JButton btnEliminarUsuario;
    private javax.swing.JButton btnFinalizarProceso;
    private javax.swing.JButton btnGenerarPDF;
    private javax.swing.JButton btnGuardarProceso;
    private javax.swing.JButton btnHabilitarUsuario;
    private javax.swing.JButton btnLimpiarUsuario;
    private javax.swing.JButton btnReactivar;
    private javax.swing.JButton btnRechazar;
    private javax.swing.JButton btnRegistrarLista;
    private javax.swing.JComboBox<String> cboEstadoUsuario;
    private javax.swing.JComboBox<String> cboProcesos;
    private javax.swing.JComboBox<String> cbxReportes;
    private javax.swing.JComboBox<String> comboBoxLetra;
    private com.toedter.calendar.JDateChooser dcFinPost;
    private com.toedter.calendar.JDateChooser dcFinVoto;
    private com.toedter.calendar.JDateChooser dcIniPost;
    private com.toedter.calendar.JDateChooser dcIniVoto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JLabel lblDesP;
    private javax.swing.JLabel lblFinPos;
    private javax.swing.JLabel lblFinVoto;
    private javax.swing.JLabel lblIniPos;
    private javax.swing.JLabel lblIniVo;
    private javax.swing.JLabel lblNombreLista;
    private javax.swing.JLabel lblReglamento;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPasswordField password;
    private javax.swing.JSpinner spnFinPost;
    private javax.swing.JSpinner spnFinVoto;
    private javax.swing.JSpinner spnIniPost;
    private javax.swing.JSpinner spnIniVoto;
    private javax.swing.JTabbedPane tabPrincipal;
    private javax.swing.JTable tblListas;
    private javax.swing.JTable tblProcesos;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextArea txtAreaPlan;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtBusquedaEst;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtIdUsuario;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreLista;
    private javax.swing.JTextArea txtReglamento;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables

    private void tblProcesos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}