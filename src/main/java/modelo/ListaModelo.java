package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class ListaModelo {

    public boolean aprobarLista(int idLista) {
    String sql = "UPDATE lista SET estado_lista = 'Aprobada' WHERE id_lista = ?";
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setInt(1, idLista);
        int filas = ps.executeUpdate();
        return filas > 0;
    } catch (Exception e) {
        System.out.println("Error al aprobar lista: " + e);
        return false;
    }
}
    // 1. Método para listar todos los datos (gestión completa)
    public DefaultTableModel obtenerListas() {
        String[] columnas = {"ID", "Nombre Lista", "Candidato", "Estado", "Motivo Rechazo"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);
        
        String sql = "SELECT * FROM lista";
        
        modelo.ConexionBDD con = new modelo.ConexionBDD();
        try (Connection c = con.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_lista");
                fila[1] = rs.getString("nombre_lista");
                fila[2] = rs.getString("id_representante"); // Ojo: aquí traes el ID, luego podrías hacer JOIN para el nombre
                fila[3] = rs.getString("estado_lista");
                fila[4] = rs.getString("motivo_rechazo");
                modelo.addRow(fila);
            }
        } catch (Exception e) {
            System.out.println("Error al listar: " + e);
        }
        return modelo;
    }

    // 2. Método para rechazar lista
    public boolean rechazarLista(int idLista, String motivo) {
        String sql = "UPDATE lista SET estado_lista = 'Rechazada', motivo_rechazo = ? WHERE id_lista = ?";
    
        modelo.ConexionBDD con = new modelo.ConexionBDD();
        try (java.sql.Connection c = con.conectar();
             java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
            ps.setString(1, motivo);
            ps.setInt(2, idLista);
        
            int filas = ps.executeUpdate();
            return filas > 0;
        
        } catch (Exception e) {
            System.out.println("Error al rechazar lista: " + e);
            return false;
        }
    }

    // 3. MÉTODO CORREGIDO: "registrarLista" (Antes se llamaba registrarListaAdmin)
    public boolean registrarLista(String nombre, String letra, String planTrabajo, String cedulaRepresentante) {
    
        modelo.ConexionBDD con = new modelo.ConexionBDD();
    
        // A. SQL para buscar ID Estudiante
        String sqlBuscarEst = "SELECT id_estudiante FROM estudiante WHERE numero_identificacion = ?";
    
        // B. SQL para buscar ID Proceso (Corregido para usar procesoelectoral)
        String sqlBuscarProceso = "SELECT id_proceso FROM procesoelectoral WHERE estado = 'Activo' LIMIT 1";
    
        // C. SQL para Insertar
        String sqlInsertar = "INSERT INTO lista (id_proceso, nombre_lista, letra_asignada, plan_trabajo, estado_lista, id_representante) " +
                             "VALUES (?, ?, ?, ?, 'Pendiente', ?)"; // Estado inicial suele ser Pendiente

        int idEstudiante = -1;
        int idProceso = -1;

        try (java.sql.Connection c = con.conectar()) {
        
            // Paso A: Obtener ID Estudiante
            try (java.sql.PreparedStatement ps = c.prepareStatement(sqlBuscarEst)) {
                ps.setString(1, cedulaRepresentante);
                java.sql.ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    idEstudiante = rs.getInt("id_estudiante");
                } else {
                    System.out.println("Cédula no encontrada.");
                    return false; 
                }
            }

            // Paso B: Obtener ID Proceso
            try (java.sql.PreparedStatement ps = c.prepareStatement(sqlBuscarProceso)) {
                java.sql.ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    idProceso = rs.getInt("id_proceso");
                } else {
                    System.out.println("No hay proceso electoral activo.");
                    return false; 
                }
            }

            // Paso C: Insertar la Lista
            try (java.sql.PreparedStatement ps = c.prepareStatement(sqlInsertar)) {
                ps.setInt(1, idProceso);
                ps.setString(2, nombre);
                ps.setString(3, letra);
                ps.setString(4, planTrabajo);
                ps.setInt(5, idEstudiante);
                ps.executeUpdate();
                return true;
            }

        } catch (Exception e) {
            System.out.println("Error registrando lista: " + e);
            return false;
        }
   }

    // 4. Método para llenar la tabla visual en la pestaña Admin
    public java.sql.ResultSet obtenerListasParaTabla() {
    // 1. SELECT con 'l.id_lista' PRIMERO
    String sql = "SELECT l.id_lista, l.nombre_lista, l.letra_asignada, l.plan_trabajo, l.estado_lista, " +
                 "e.nombres, e.numero_identificacion, e.correo_institucional " +
                 "FROM lista l " +
                 "LEFT JOIN estudiante e ON l.id_representante = e.id_estudiante"; 
                 // El LEFT JOIN asegura que salga la lista aunque el estudiante no exista
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try {
        java.sql.Connection c = con.conectar();
        java.sql.PreparedStatement ps = c.prepareStatement(sql);
        return ps.executeQuery();
    } catch (Exception e) {
        System.out.println("Error SQL: " + e);
        return null;
    }
}
}