package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PostulacionModelo {

    // -------------------------------------------------------------------------
    // 1. OBTENER EL PROCESO ELECTORAL ACTIVO
    // (Necesario para llenar la columna 'id_proceso' de la tabla 'lista')
    // -------------------------------------------------------------------------
    public int obtenerProcesoActivo() {
        // NOTA: Usamos las fechas de votación porque son las columnas que TIENES en tu BD.
        String sql = "SELECT id_proceso FROM procesoelectoral " +
                     "WHERE NOW() BETWEEN fecha_inicio_votacion AND fecha_fin_votacion " +
                     "LIMIT 1";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = new ConexionBDD().conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id_proceso");
            }
        } catch (SQLException e) {
            System.out.println("Error buscando proceso activo: " + e);
        } finally {
            try { if(rs!=null) rs.close(); if(ps!=null) ps.close(); if(con!=null) con.close(); } catch(SQLException e){}
        }
        return -1; // Retorna -1 si no hay elecciones activas ahora mismo
    }

    // -------------------------------------------------------------------------
    // 2. REGISTRAR LA LISTA (El INSERT que pediste)
    // -------------------------------------------------------------------------
    public boolean registrarLista(String nombreLista, String letra, String planTrabajo, int idRepresentante) {
        
        // Paso A: Buscamos el ID del proceso actual
        int idProceso = obtenerProcesoActivo();
        if (idProceso == -1) {
            System.out.println("No se puede guardar: No hay un proceso electoral activo (o revisa las fechas).");
            return false;
        }

        // Paso B: Verificar si este estudiante YA tiene una lista (para no duplicar)
        if (yaTieneLista(idRepresentante, idProceso)) {
            return false; 
        }

        // Paso C: El SQL EXACTO para tu tabla 'lista'
        String sql = "INSERT INTO lista " +
                     "(id_proceso, nombre_lista, letra_asignada, plan_trabajo, estado_lista, id_representante) " +
                     "VALUES (?, ?, ?, ?, 'Pendiente', ?)";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = new ConexionBDD().conectar();
            ps = con.prepareStatement(sql);

            ps.setInt(1, idProceso);          // Columna: id_proceso
            ps.setString(2, nombreLista);     // Columna: nombre_lista
            ps.setString(3, letra);           // Columna: letra_asignada
            ps.setString(4, planTrabajo);     // Columna: plan_trabajo
            // 'Pendiente' ya está escrito en el SQL fijo
            ps.setInt(5, idRepresentante);    // Columna: id_representante

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar en tabla lista: " + e);
            return false;
        } finally {
            try { if(ps!=null) ps.close(); if(con!=null) con.close(); } catch(SQLException e){}
        }
    }

    // -------------------------------------------------------------------------
    // 3. VALIDACIÓN DE REQUISITOS (La que hicimos antes)
    // -------------------------------------------------------------------------
    public String validarRequisitosCandidato(int idEstudiante) {
        // ... (Aquí va el código de validación de 50%, activo, etc. que ya tenías)
        // Si quieres te lo pego completo otra vez, pero asumo que ya lo tienes del paso anterior.
        // Para que compile rápido, aquí está la versión resumida funcional:
        
        String sql = "SELECT estado, porcentaje_avance, numero_carreras, tiene_arrastres FROM estudiante WHERE id_estudiante = ?";
        try (Connection con = new ConexionBDD().conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                if (!"Activo".equalsIgnoreCase(rs.getString("estado"))) return "Debe ser estudiante Activo.";
                if (rs.getDouble("porcentaje_avance") < 50) return "Requiere 50% de avance.";
                if (rs.getInt("numero_carreras") != 1) return "Solo una carrera a la vez.";
                if (rs.getInt("tiene_arrastres") == 1) return "Tiene arrastres pendientes.";
                return "OK";
            }
        } catch (Exception e) { return "Error BD: " + e; }
        return "Estudiante no encontrado.";
    }

    // Método auxiliar para evitar duplicados
    private boolean yaTieneLista(int idEstudiante, int idProceso) {
        String sql = "SELECT id_lista FROM lista WHERE id_representante = ? AND id_proceso = ?";
        try (Connection con = new ConexionBDD().conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idProceso);
            return ps.executeQuery().next();
        } catch (Exception e) { return false; }
    }
}