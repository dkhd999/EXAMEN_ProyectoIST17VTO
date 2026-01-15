package modelo;

// 1. AQUÍ VAN LOS IMPORTS
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

// 2. LA CLASE DEBE ABRIRSE AQUÍ (No olvides esta línea)
public class ConvocatoriaModelo {

    // ... (Aquí pueden ir otros métodos que ya tengas) ...
public boolean crearProceso(String titulo, String descripcion, String reglamento, 
                            java.sql.Timestamp iniPost, java.sql.Timestamp finPost, 
                            java.sql.Timestamp iniVoto, java.sql.Timestamp finVoto,
                            int idCreador) {
    
    String sql = "INSERT INTO procesoelectoral " +
                 "(titulo, descripcion, reglamento, " +
                 "fecha_inicio_postulacion, fecha_fin_postulacion, " +
                 "fecha_inicio_votacion, fecha_fin_votacion, " +
                 "estado, id_creador) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?, 'Activo', ?)"; 
                 // Nota: Lo guardamos directamente como 'Activo'
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setString(1, titulo);
        ps.setString(2, descripcion);
        ps.setString(3, reglamento);
        ps.setTimestamp(4, iniPost);
        ps.setTimestamp(5, finPost);
        ps.setTimestamp(6, iniVoto);
        ps.setTimestamp(7, finVoto);
        ps.setInt(8, idCreador); // El ID del admin que está creando esto
        
        ps.executeUpdate();
        return true;
        
    } catch (Exception e) {
        System.out.println("Error al crear proceso: " + e);
        return false;
    }
}
    // 3. AQUÍ VA TU NUEVO MÉTODO (Ya limpio y con imports)
    public boolean actualizarCronograma(Timestamp iniPost, Timestamp finPost, Timestamp iniVoto, Timestamp finVoto) {
        // Actualizamos SOLO el proceso que está 'Activo'
        String sql = "UPDATE eleccion SET " +
                     "fecha_inicio_postulacion = ?, " +
                     "fecha_fin_postulacion = ?, " +
                     "fecha_inicio_votacion = ?, " +
                     "fecha_fin_votacion = ? " +
                     "WHERE estado = 'Activo'";
        
        modelo.ConexionBDD con = new modelo.ConexionBDD();
        
        try (Connection c = con.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            
            ps.setTimestamp(1, iniPost);
            ps.setTimestamp(2, finPost);
            ps.setTimestamp(3, iniVoto);
            ps.setTimestamp(4, finVoto);
            
            int filas = ps.executeUpdate();
            return filas > 0; // Retorna true si encontró y actualizó algo
            
        } catch (Exception e) {
            System.out.println("Error al actualizar cronograma: " + e);
            return false;
        }
    }
    public String obtenerNombreProcesoActivo() {
    String sql = "SELECT nombre_eleccion FROM eleccion WHERE estado = 'Activo' LIMIT 1";
    String nombre = null;
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        
        if (rs.next()) {
            nombre = rs.getString("nombre_eleccion");
        }
        
    } catch (Exception e) {
        System.out.println("Error al buscar nombre proceso: " + e);
    }
    return nombre;
   }
    
    public java.util.ArrayList<ProcesoCombo> obtenerTodosLosProcesos() {
    java.util.ArrayList<ProcesoCombo> lista = new java.util.ArrayList<>();
    
    // 1. CAMBIO IMPORTANTE: Usamos la tabla 'procesoelectoral' y columnas 'titulo' y 'estado'
    // NOTA: Asumí que la columna ID se llama 'id_proceso'. Si se llama 'id_procesoint', cámbialo abajo.
    String sql = "SELECT id_proceso, titulo, estado FROM procesoelectoral ORDER BY id_proceso DESC";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            // Obtenemos los datos con los NOMBRES NUEVOS de columnas
            int id = rs.getInt("id_proceso"); 
            String nombre = rs.getString("titulo");
            String estado = rs.getString("estado");
            
            // Concatenamos: "Elección Rectores [Activo]"
            String nombreParaMostrar = nombre + " [" + estado + "]";
            
            lista.add(new ProcesoCombo(id, nombreParaMostrar));
        }
        
    } catch (Exception e) {
        System.out.println("Error al cargar procesos en el combo: " + e);
        e.printStackTrace(); // Esto te mostrará el error exacto en la consola (letras rojas)
    }
    return lista;
}

// 2. Método para ACTUALIZAR fechas usando el ID ESPECÍFICO
    public boolean actualizarCronogramaPorId(int idEleccion, java.sql.Timestamp iniPost, java.sql.Timestamp finPost, java.sql.Timestamp iniVoto, java.sql.Timestamp finVoto) {
    String sql = "UPDATE eleccion SET " +
                 "fecha_inicio_postulacion = ?, " +
                 "fecha_fin_postulacion = ?, " +
                 "fecha_inicio_votacion = ?, " +
                 "fecha_fin_votacion = ? " +
                 "WHERE id_eleccion = ?"; // <--- Aquí usamos el ID
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setTimestamp(1, iniPost);
        ps.setTimestamp(2, finPost);
        ps.setTimestamp(3, iniVoto);
        ps.setTimestamp(4, finVoto);
        ps.setInt(5, idEleccion); // Pasamos el ID que viene del Combo
        
        int filas = ps.executeUpdate();
        return filas > 0;
        
    } catch (Exception e) {
        System.out.println("Error al actualizar cronograma: " + e);
        return false;
    }
    }
    public java.sql.ResultSet obtenerFechasPorId(int idEleccion) {
    // Retornamos el ResultSet para procesarlo en la vista (o podrías crear un objeto, pero esto es más rápido)
    String sql = "SELECT fecha_inicio_postulacion, fecha_fin_postulacion, fecha_inicio_votacion, fecha_fin_votacion " +
                 "FROM eleccion WHERE id_eleccion = ?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try {
        java.sql.Connection c = con.conectar();
        java.sql.PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, idEleccion);
        return ps.executeQuery(); // Ojo: La vista deberá cerrar la conexión o manejar esto con cuidado
    } catch (Exception e) {
        System.out.println("Error al obtener fechas: " + e);
        return null;
    }
    }
}