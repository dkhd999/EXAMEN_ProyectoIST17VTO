package modelo;

// 1. AQUÍ VAN LOS IMPORTS
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

// 2. LA CLASE DEBE ABRIRSE AQUÍ (No olvides esta línea)
public class ConvocatoriaModelo {

    // ... (Aquí pueden ir otros métodos que ya tengas) ...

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
}