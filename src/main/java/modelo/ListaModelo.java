package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class ListaModelo {

    // --- AQUÍ EMPIEZA LA CLASE ---

    // 1. Método para listar (Seguramente ya lo tenías, lo pongo por si acaso)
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
                fila[2] = rs.getString("nombre_candidato"); // Ajusta al nombre real de tu columna
                fila[3] = rs.getString("estado");
                fila[4] = rs.getString("motivo_rechazo");
                modelo.addRow(fila);
            }
        } catch (Exception e) {
            System.out.println("Error al listar: " + e);
        }
        return modelo;
    }

    // 2. EL MÉTODO NUEVO (Ahora sí está dentro de la clase)
    public boolean rechazarLista(int idLista, String motivo) {
        // CORRECCIÓN: Tu columna se llama 'estado_lista', no 'estado'
    String sql = "UPDATE lista SET estado_lista = 'Rechazada', motivo_rechazo = ? WHERE id_lista = ?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setString(1, motivo);
        ps.setInt(2, idLista);
        
        int filas = ps.executeUpdate();
        return filas > 0; // Devuelve true solo si realmente actualizó algo
        
    } catch (Exception e) {
        System.out.println("Error al rechazar lista: " + e);
        return false;
        }
    }
        public boolean registrarListaAdmin(String nombre, String letra, String planTrabajo, String cedulaRepresentante) {
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    
    // 1. Buscamos el ID del estudiante usando la cédula que escribiste en "Buscar Estudiante"
    String sqlBuscarEst = "SELECT id_estudiante FROM estudiante WHERE numero_identificacion = ?";
    
    // 2. Buscamos el ID del proceso electoral que esté 'Activo'
    String sqlBuscarProceso = "SELECT id_eleccion FROM eleccion WHERE estado = 'Activo' LIMIT 1";
    
    // 3. Insertamos respetando TU tabla
    String sqlInsertar = "INSERT INTO lista (id_proceso, nombre_lista, letra_asignada, plan_trabajo, estado_lista, id_representante) " +
                         "VALUES (?, ?, ?, ?, 'Aprobada', ?)";

    int idEstudiante = -1;
    int idProceso = -1;

    try (java.sql.Connection c = con.conectar()) {
        
        // A. Obtener ID Estudiante
        try (java.sql.PreparedStatement ps = c.prepareStatement(sqlBuscarEst)) {
            ps.setString(1, cedulaRepresentante);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idEstudiante = rs.getInt("id_estudiante");
            } else {
                return false; // Cédula no encontrada
            }
        }

        // B. Obtener ID Proceso
        try (java.sql.PreparedStatement ps = c.prepareStatement(sqlBuscarProceso)) {
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idProceso = rs.getInt("id_eleccion");
            } else {
                System.out.println("No hay proceso activo");
                return false; 
            }
        }

        // C. Insertar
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
        System.out.println("Error: " + e);
        return false;
    }
   }
} // --- AQUÍ TERMINA LA CLASE (No borres esta llave) ---