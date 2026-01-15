package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import javax.swing.table.DefaultTableModel;

public class VotoModelo {

    public VotoModelo() {
    }

    // --- RF-13: VALIDAR SI LA ELECCIÓN ESTÁ ABIERTA ---
  // --- 1. VALIDAR SI LA ELECCIÓN ESTÁ ABIERTA ---
    public boolean esHorarioValido(int idProceso) {
        String sql = "SELECT fecha_inicio_votacion, fecha_fin_votacion FROM ProcesoElectoral WHERE id_proceso = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProceso);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                java.sql.Timestamp inicio = rs.getTimestamp("fecha_inicio_votacion");
                java.sql.Timestamp fin = rs.getTimestamp("fecha_fin_votacion");
                java.util.Date ahora = new java.util.Date();
                con.close();
                return ahora.after(inicio) && ahora.before(fin);
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error verificando horario: " + e);
        }
        return false;
    }

    // --- VALIDAR SI EL ESTUDIANTE YA VOTÓ ---
   public boolean yaVoto(int idEstudiante) {
        boolean voto = false;
        String sql = "SELECT ha_votado FROM Estudiante WHERE id_estudiante = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                voto = rs.getBoolean("ha_votado"); 
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error verificando estado estudiante: " + e);
        }
        return voto;
    }

    // --- RF-15: REGISTRAR VOTO Y BLOQUEAR ESTUDIANTE (TRANSACCIÓN) ---
    // Agregamos idEstudiante para poder marcarlo
  public boolean registrarVotoSeguro(int idProceso, int idLista, int idEstudiante) {
    Connection con = null;
    PreparedStatement psInsertarVoto = null;
    PreparedStatement psMarcarEstudiante = null;
    
    // --- IMPRIMIR DATOS PARA DEPURAR ---
    System.out.println("--- INICIO INTENTO DE VOTO ---");
    System.out.println("DEBUG: ID Proceso recibido: " + idProceso);
    System.out.println("DEBUG: ID Lista recibida: " + idLista);
    System.out.println("DEBUG: ID Estudiante recibido: " + idEstudiante);

    if (idProceso <= 0 || idEstudiante <= 0) {
        System.out.println("ERROR: ID de Proceso o Estudiante inválidos (son 0 o negativos).");
        return false;
    }

    String sqlVoto = "INSERT INTO voto (id_proceso, id_lista, fecha_registro) VALUES (?, ?, NOW())";
    // OJO: Asegúrate que tu tabla se llame 'estudiante' y la columna 'ha_votado'
    String sqlUpdateEstudiante = "UPDATE estudiante SET ha_votado = 1 WHERE id_estudiante = ?";

    try {
        ConexionBDD conexion = new ConexionBDD();
        con = conexion.conectar();
        
        // Desactivamos el auto-guardado para manejar transacción
        con.setAutoCommit(false); 

        // 1. INSERTAR VOTO
        psInsertarVoto = con.prepareStatement(sqlVoto);
        psInsertarVoto.setInt(1, idProceso);
        
        if (idLista == 0) {
             psInsertarVoto.setNull(2, java.sql.Types.INTEGER); // Voto Nulo
             System.out.println("DEBUG: Registrando voto NULO/BLANCO");
        } else {
             psInsertarVoto.setInt(2, idLista);
             System.out.println("DEBUG: Registrando voto por Lista ID: " + idLista);
        }
        
        int filasVoto = psInsertarVoto.executeUpdate();
        System.out.println("DEBUG: Voto insertado. Filas afectadas: " + filasVoto);

        // 2. MARCAR ESTUDIANTE
        psMarcarEstudiante = con.prepareStatement(sqlUpdateEstudiante);
        psMarcarEstudiante.setInt(1, idEstudiante);
        int filasEstudiante = psMarcarEstudiante.executeUpdate();
        System.out.println("DEBUG: Estudiante actualizado. Filas afectadas: " + filasEstudiante);

        // 3. CONFIRMAR TODO
        if (filasVoto > 0 && filasEstudiante > 0) {
            con.commit(); 
            System.out.println("EXITO: Transacción completada correctamente.");
            return true;
        } else {
            con.rollback(); 
            System.out.println("FALLO: Una de las operaciones no afectó filas. Haciendo Rollback.");
            return false;
        }

    } catch (SQLException e) {
        System.err.println("ERROR CRÍTICO SQL: " + e.getMessage());
        e.printStackTrace(); // Esto imprimirá el error exacto
        if (con != null) {
            try { 
                con.rollback(); 
                System.out.println("DEBUG: Rollback ejecutado por error SQL.");
            } catch (SQLException ex) {}
        }
        return false;
    } finally {
        try {
            if (con != null) con.close();
        } catch (SQLException e) {}
    }
}
  
    public int obtenerProcesoActivo() {
        String sql = "SELECT id_proceso FROM ProcesoElectoral WHERE estado = 'Activo' ORDER BY id_proceso DESC LIMIT 1"; 
        
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_proceso");
                con.close();
                return id;
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error buscando proceso: " + e);
        }
        return -1;
    }
    // --- NUEVO: OBTENER LISTAS PARA LA TABLA (DINÁMICO) ---
    public javax.swing.table.DefaultTableModel obtenerListasParaTabla() {
        // Definimos las columnas que verá el usuario
        javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel();
        modeloTabla.addColumn("ID"); // Lo ocultaremos luego
        modeloTabla.addColumn("Nombre de Lista");
        modeloTabla.addColumn("Candidato");
        modeloTabla.addColumn("Propuesta");

        String sql = "SELECT id_lista, nombre_lista, candidato_nombre, propuesta FROM listas WHERE estado = 'Aprobada'";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ConexionBDD conexion = new ConexionBDD();
            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id_lista");
                fila[1] = rs.getString("nombre_lista");
                fila[2] = rs.getString("candidato_nombre");
                fila[3] = rs.getString("propuesta");
                modeloTabla.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error cargando listas: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {}
        }
        return modeloTabla;
    }

    public int obtenerIdEstudiante(String datoIdentificador) {
        int id = -1;
        String sql = "SELECT id_estudiante FROM estudiante WHERE correo_institucional = ? OR numero_identificacion = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, datoIdentificador);
            ps.setString(2, datoIdentificador);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                id = rs.getInt("id_estudiante");
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error obteniendo ID estudiante: " + e);
        }
        return id;
    }

   public int obtenerIdListaPorLetra(String letra, int idProceso) {
        int idLista = -1;
        String sql = "SELECT id_lista FROM lista WHERE letra_asignada = ? AND id_proceso = ? AND estado_lista = 'Aprobada'";
        
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, letra);
            ps.setInt(2, idProceso);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                idLista = rs.getInt("id_lista");
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error buscando lista: " + e);
        }
        return idLista;
    }

    public DefaultTableModel obtenerResultadosVotacion() {
       // 1. Definimos las columnas de la tabla
        javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel();
        modeloTabla.addColumn("Opción / Lista");
        modeloTabla.addColumn("Total Votos");

        // 2. Buscamos el proceso (puedes usar tu método para obtener el activo o el último)
        int idProceso = obtenerProcesoActivo(); 
        // Si devuelve -1 (porque ya acabó), podrías necesitar forzar el ID, por ejemplo:
        if (idProceso == -1) idProceso = 104; // CAMBIA ESTO POR TU LÓGICA SI ES NECESARIO

        ConexionBDD conexion = new ConexionBDD();
        java.sql.Connection con = null;
        java.sql.PreparedStatement ps = null;
        java.sql.ResultSet rs = null;

        try {
            con = conexion.conectar();

            // A) Contar votos por cada Lista (A, B, C...)
            String sqlListas = "SELECT l.letra_asignada, COUNT(v.id_voto) as total " +
                               "FROM lista l " +
                               "LEFT JOIN voto v ON l.id_lista = v.id_lista " +
                               "WHERE l.id_proceso = ? " +
                               "GROUP BY l.id_lista, l.letra_asignada";
            
            ps = con.prepareStatement(sqlListas);
            ps.setInt(1, idProceso);
            rs = ps.executeQuery();

            while (rs.next()) {
                String lista = "Lista " + rs.getString("letra_asignada");
                int total = rs.getInt("total");
                modeloTabla.addRow(new Object[]{lista, total});
            }
            rs.close();
            ps.close();

            // B) Contar votos Nulos (donde id_lista es NULL o 0)
            String sqlNulos = "SELECT COUNT(*) as total FROM voto WHERE id_proceso = ? AND (id_lista IS NULL OR id_lista = 0)";
            ps = con.prepareStatement(sqlNulos);
            ps.setInt(1, idProceso);
            rs = ps.executeQuery();

            if (rs.next()) {
                int nulos = rs.getInt("total");
                modeloTabla.addRow(new Object[]{"NULOS", nulos});
            }

        } catch (java.sql.SQLException e) {
            System.err.println("Error calculando resultados: " + e);
        } finally {
            try {
                if (con != null) con.close();
            } catch (java.sql.SQLException ex) {}
        }
        return modeloTabla;
    }
    public boolean yaFinalizoProceso(int idProceso) {
        // La lógica es: Si la hora actual es MAYOR que la fecha de fin, ya acabó.
        String sql = "SELECT fecha_fin_votacion FROM ProcesoElectoral WHERE id_proceso = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProceso);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                java.sql.Timestamp fechaFin = rs.getTimestamp("fecha_fin_votacion");
                java.util.Date ahora = new java.util.Date();
                
                con.close();
                // Retorna VERDADERO si 'ahora' es después de 'fechaFin'
                return ahora.after(fechaFin);
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error verificando fin de proceso: " + e);
        }
        return false;
    }
          
}