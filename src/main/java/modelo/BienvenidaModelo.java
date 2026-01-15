package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class BienvenidaModelo {
    
    private final ConexionBDD conexion;

    public BienvenidaModelo() {
        this.conexion = new ConexionBDD();
    }

    // --- 1. VALIDAR ADMINISTRADOR ---
    public boolean validarAdministrador(String usuario, String password) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        // Tabla: administrador
        String sql = "SELECT * FROM administrador WHERE correo_usuario = ? AND password_hash = ?";

        try {
            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error Admin: " + e.toString());
        } finally {
            cerrar(con, ps, rs);
        }
        return false; 
    }

    // --- 2. VALIDAR ESTUDIANTE ---
    public boolean validarEstudiante(String usuario, String password) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        // Validamos usuario contra 'numero_identificacion' O 'correo_institucional'
        String sql = "SELECT * FROM estudiante WHERE (numero_identificacion = ? OR correo_institucional = ?) AND password_hash = ?";

        try {
            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, usuario); 
            ps.setString(2, usuario); 
            ps.setString(3, password); 
            
            rs = ps.executeQuery();

            if (rs.next()) {
                // (Opcional) Aquí podrías validar si el estado es 'Activo'
                return true;
            }

        } catch (SQLException e) {
            System.err.println("Error Estudiante: " + e.toString());
        } finally {
            cerrar(con, ps, rs);
        }
        return false;
    }

    // --- 3. VERIFICAR SI YA VOTÓ ---
    public boolean yaVoto(String cedula) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        // Verifica si 'ha_votado' es 1
        String sql = "SELECT ha_votado FROM estudiante WHERE numero_identificacion = ?";

        try {
            con = conexion.conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, cedula);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("ha_votado") == 1;
            }
        } catch (SQLException e) {
            System.err.println("Error verificando voto: " + e.toString());
        } finally {
            cerrar(con, ps, rs);
        }
        return false; 
    }

    // --- 4. VERIFICAR ETAPA (FECHAS) ---
    public int verificarEtapa() {
        Connection con = new ConexionBDD().conectar();
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        // NOTA: Usamos 'procesoelectoral' (sin guion bajo) como corregimos antes
        String sql = "SELECT * FROM procesoelectoral WHERE estado = 'Activo' LIMIT 1";

        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                // Obtenemos las fechas de la BD
                Timestamp inicioPost = rs.getTimestamp("fecha_inicio_postulacion");
                Timestamp finPost    = rs.getTimestamp("fecha_fin_postulacion");
                Timestamp inicioVoto = rs.getTimestamp("fecha_inicio_votacion");
                Timestamp finVoto    = rs.getTimestamp("fecha_fin_votacion");
                
                // Fecha y hora actual del sistema
                Timestamp ahora = new Timestamp(System.currentTimeMillis());

                // Lógica de comparación
                if (ahora.after(inicioPost) && ahora.before(finPost)) {
                    return 1; // ETAPA POSTULACIÓN
                } 
                else if (ahora.after(inicioVoto) && ahora.before(finVoto)) {
                    return 2; // ETAPA VOTACIÓN
                }
            }
        } catch (SQLException e) {
            System.err.println("Error verificando etapa: " + e);
        } finally {
            try { if(rs!=null) rs.close(); if(ps!=null) ps.close(); if(con!=null) con.close(); } catch(SQLException e){}
        }
        
        return 0; // Si no cae en ningún rango o no hay proceso activo
    }

    /**
     * Método auxiliar para obtener el ID numérico (PK) usando la cédula.
     * Necesario para abrir la VistaPostulacion.
     */
    public int obtenerIdEstudiante(String usuario) { // Cambié nombre de var 'cedula' a 'usuario'
    int id = -1;
    Connection con = new ConexionBDD().conectar();
    PreparedStatement ps = null;
    ResultSet rs = null;
    
    // CORRECCIÓN: Buscamos por Cédula O por Correo, igual que en el login
    String sql = "SELECT id_estudiante FROM estudiante WHERE numero_identificacion = ? OR correo_institucional = ?";
    
    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, usuario);
        ps.setString(2, usuario); // Se repite para el segundo ?
        
        rs = ps.executeQuery();
        if (rs.next()) {
            id = rs.getInt("id_estudiante");
        }
    } catch (SQLException e) {
        System.err.println("Error obteniendo ID estudiante: " + e);
    } finally {
        cerrar(con, ps, rs);
    }
    return id;
        }

    private void cerrar(Connection con, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            System.err.println("Error cerrando conexión: " + e.getMessage());
        }
    }
    }
