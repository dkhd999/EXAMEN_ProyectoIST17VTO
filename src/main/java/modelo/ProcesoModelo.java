package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import modelo.ConexionBDD;
import vista.VistaPostulacion;

public class ProcesoModelo {

    public boolean insertarProceso(String titulo, String desc, String regl, 
                                   Timestamp f1, Timestamp f2, Timestamp f3, Timestamp f4) {

        String sql = "INSERT INTO procesoelectoral (titulo, descripcion, reglamento, " +
                     "fecha_inicio_postulacion, fecha_fin_postulacion, " +
                     "fecha_inicio_votacion, fecha_fin_votacion, estado, id_creador) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, 'Activo', 1)";

        // 1. CREAMOS EL OBJETO DE CONEXIÓN (El paso que faltaba)
        ConexionBDD objetoConexion = new ConexionBDD();

        // 2. USAMOS ESE OBJETO PARA CONECTAR
        try (Connection con = objetoConexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, desc);
            ps.setString(3, regl);
            ps.setTimestamp(4, f1); 
            ps.setTimestamp(5, f2);
            ps.setTimestamp(6, f3);
            ps.setTimestamp(7, f4);
            
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }
        public java.util.ArrayList<Object[]> listarProcesos() {
        
        java.util.ArrayList<Object[]> lista = new java.util.ArrayList<>();
        // Asegúrate que los nombres de columnas coincidan con tu BD
        String sql = "SELECT id_proceso, titulo, fecha_inicio_votacion, fecha_fin_votacion, estado FROM procesoelectoral";
        
        // Creamos la conexión
        ConexionBDD objetoConexion = new ConexionBDD();
        
        try (java.sql.Connection con = objetoConexion.conectar();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                // Llenamos cada fila con los datos de la BD
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id_proceso");
                fila[1] = rs.getString("titulo");
                fila[2] = rs.getString("fecha_inicio_votacion");
                fila[3] = rs.getString("fecha_fin_votacion");
                fila[4] = rs.getString("estado");
                
                lista.add(fila);
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    public java.util.ArrayList<String> obtenerNombresProcesos() {
        java.util.ArrayList<String> nombres = new java.util.ArrayList<>();
        // Solo traemos los procesos que están 'Activos'
        String sql = "SELECT titulo FROM procesoelectoral WHERE estado = 'Activo'";
        
        ConexionBDD objetoConexion = new ConexionBDD();
        try (java.sql.Connection con = objetoConexion.conectar();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                nombres.add(rs.getString("titulo"));
            }
        } catch (Exception e) {
            System.out.println("Error al cargar combo: " + e.getMessage());
        }
        return nombres;
    }
    
    // Método auxiliar para obtener el ID dado un título (lo necesitaremos al guardar)
    public int obtenerIdPorTitulo(String titulo) {
        String sql = "SELECT id_proceso FROM procesoelectoral WHERE titulo = ?";
        ConexionBDD objetoConexion = new ConexionBDD();
        try (java.sql.Connection con = objetoConexion.conectar();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, titulo);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_proceso");
            }
        } catch (Exception e) { }
        return 0; // Si falla retorna 0
    }
    
    // Método que devuelve TRUE si hoy es día de postulación
    public boolean estamosEnEtapaPostulacion() {
        
        // 1. Usamos fecha_inicio_postulacion y fecha_fin_postulacion
        // 2. Agregamos "estado = 'Activo'" para mayor seguridad
        String sql = "SELECT id_proceso FROM procesoelectoral " +
                     "WHERE estado = 'Activo' " + 
                     "AND NOW() BETWEEN fecha_inicio_postulacion AND fecha_fin_postulacion " +
                     "LIMIT 1";
        
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean esMomentoDePostular = rs.next(); // Si encuentra algo, es TRUE
            
            // --- BLOQUE DE DEPURACIÓN (Borrar después) ---
            if(esMomentoDePostular) {
                System.out.println(" El sistema detectó que es hora de POSTULAR.");
            } else {
                System.out.println(" El sistema cree que NO es hora. Revisa la hora de tu PC vs Base de Datos.");
            }
            // ---------------------------------------------

            con.close();
            return esMomentoDePostular;
            
        } catch (SQLException e) {
            System.out.println("Error verificando fechas: " + e);
            return false;
        }
    }
    public int verificarEtapaActual() {
    int estado = 0; // 0=Nada, 1=Postulación, 2=Votación
    
    // CORRECCIÓN CRÍTICA:
    // 1. "ORDER BY id_proceso DESC" asegura que lea el ID 102 (el último) y no el 1.
    // 2. "WHERE estado = 'Activo'" asegura que no lea borradores.
    String sql = "SELECT fecha_inicio_postulacion, fecha_fin_postulacion, " +
                 "fecha_inicio_votacion, fecha_fin_votacion " +
                 "FROM procesoelectoral " +
                 "WHERE estado = 'Activo' " + 
                 "ORDER BY id_proceso DESC LIMIT 1"; 

    ConexionBDD objetoConexion = new ConexionBDD();
    
    try (Connection con = objetoConexion.conectar();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            Timestamp inicioPost = rs.getTimestamp("fecha_inicio_postulacion");
            Timestamp finPost = rs.getTimestamp("fecha_fin_postulacion");
            Timestamp inicioVoto = rs.getTimestamp("fecha_inicio_votacion");
            Timestamp finVoto = rs.getTimestamp("fecha_fin_votacion");

            java.util.Date hoy = new java.util.Date();

            // LÓGICA DE PRIORIDAD:
            // Si hoy es 10 de Enero:
            // inicioPost (01) < HOY (10) < finPost (11) -> ENTRA AQUÍ
            if (hoy.after(inicioPost) && hoy.before(finPost)) {
                return 1; // RETORNA 1 (POSTULACIÓN)
            }

            // Si fuera 13 de Enero:
            if (hoy.after(inicioVoto) && hoy.before(finVoto)) {
                return 2; // RETORNA 2 (VOTACIÓN)
            }
        }
    } catch (Exception e) {
        System.out.println("Error: " + e);
    }
    return estado;
    }
}
