package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class VotoModelo {

    public VotoModelo() {
    }

    // --- RF-13: VALIDAR SI LA ELECCIÓN ESTÁ ABIERTA ---
    public boolean esHorarioValido(int idProceso) {
        // Necesitamos saber cuándo empieza y termina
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
                // Retorna VERDADERO solo si la hora actual está dentro del rango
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
        String sql = "SELECT ha_votado FROM Estudiante WHERE id_estudiante = ?"; // Asegúrate que tu tabla Estudiante tenga esta columna
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                // Si es 1 (true), ya votó. Si es 0 (false), puede votar.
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
        PreparedStatement psVerificar = null;
        ResultSet rs = null;

        // SQL 1: Verificar si ya votó (Ahora sí podemos verificarlo)
        String sqlVerificar = "SELECT ha_votado FROM estudiante WHERE id_estudiante = ?";
        
        // SQL 2: Insertar el voto (Anónimo)
        String sqlVoto = "INSERT INTO voto (id_proceso, id_lista, fecha_registro) VALUES (?, ?, NOW())";
        
        // SQL 3: Marcar al estudiante (Bloquearlo)
        String sqlUpdateEstudiante = "UPDATE estudiante SET ha_votado = 1 WHERE id_estudiante = ?";

        try {
            ConexionBDD conexion = new ConexionBDD();
            con = conexion.conectar();
            
            // --- PASO CRÍTICO: Desactivar autoguardado para usar Transacción ---
            con.setAutoCommit(false); 

            // 1. VERIFICAR SI YA VOTÓ
            psVerificar = con.prepareStatement(sqlVerificar);
            psVerificar.setInt(1, idEstudiante);
            rs = psVerificar.executeQuery();
            
            if (rs.next()) {
                int estadoVoto = rs.getInt("ha_votado");
                if (estadoVoto == 1) {
                    System.out.println(" Este estudiante ya votó.");
                    return false; // Detenemos todo
                }
            }

            // 2. INSERTAR EL VOTO
            psInsertarVoto = con.prepareStatement(sqlVoto);
            psInsertarVoto.setInt(1, idProceso);
            psInsertarVoto.setInt(2, idLista);
            int filasVoto = psInsertarVoto.executeUpdate();

            // 3. MARCAR AL ESTUDIANTE
            psMarcarEstudiante = con.prepareStatement(sqlUpdateEstudiante);
            psMarcarEstudiante.setInt(1, idEstudiante);
            int filasEstudiante = psMarcarEstudiante.executeUpdate();

            // --- CONFIRMAR TRANSACCIÓN ---
            if (filasVoto > 0 && filasEstudiante > 0) {
                con.commit(); // ¡GUARDAR TODO!
                return true;
            } else {
                con.rollback(); // Cancelar si algo falló
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error en transacción de voto: " + e.getMessage());
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) {}
            }
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (psVerificar != null) psVerificar.close();
                if (psInsertarVoto != null) psInsertarVoto.close();
                if (psMarcarEstudiante != null) psMarcarEstudiante.close();
                if (con != null) con.close();
            } catch (SQLException e) {}
        }
    }
    public int obtenerProcesoActivo() {
        // Esta consulta busca un proceso donde la fecha actual (NOW) 
        // esté entre el inicio y el fin de la votación.
        String sql = "SELECT id_proceso FROM ProcesoElectoral " +
                     "WHERE NOW() BETWEEN fecha_inicio_votacion AND fecha_fin_votacion " +
                     "LIMIT 1"; 
        
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            ConexionBDD conexion = new ConexionBDD();
            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id_proceso"); // ¡Encontramos el ID correcto!
            }
        } catch (SQLException e) {
            System.err.println("Error buscando proceso activo: " + e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {}
        }
        return -1;
    }
}