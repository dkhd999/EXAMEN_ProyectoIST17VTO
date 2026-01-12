package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class AdminModelo {

    // --- RF-04 y RF-05: CREAR PROCESO ELECTORAL ---
    public boolean crearProceso(String titulo, String desc, String reglamento, 
                                String iniPost, String finPost, String iniVoto, String finVoto) {
        
        String sql = "INSERT INTO ProcesoElectoral "
                   + "(titulo, descripcion, reglamento, fecha_inicio_postulacion, "
                   + "fecha_fin_postulacion, fecha_inicio_votacion, fecha_fin_votacion, estado, id_creador) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, 'Activo', 1)"; // Asumimos Admin ID 1 por ahora

        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, titulo);
            ps.setString(2, desc);
            ps.setString(3, reglamento);
            // Convertimos los Strings de fecha a formato SQL
            ps.setString(4, iniPost); 
            ps.setString(5, finPost);
            ps.setString(6, iniVoto);
            ps.setString(7, finVoto);

            ps.executeUpdate();
            con.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al crear proceso: " + e);
            return false;
        }
    }

    // --- RF-09: VER LISTAS PARA APROBAR ---
    public DefaultTableModel obtenerListasPendientes() {
        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("ID");
        tabla.addColumn("Nombre Lista");
        tabla.addColumn("Estado Actual");

        String sql = "SELECT id_lista, nombre_lista, estado_lista FROM Lista WHERE estado_lista = 'Pendiente'";
        
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Object[] fila = new Object[3];
                fila[0] = rs.getInt("id_lista");
                fila[1] = rs.getString("nombre_lista");
                fila[2] = rs.getString("estado_lista");
                tabla.addRow(fila);
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error al cargar listas: " + e);
        }
        return tabla;
    }

    // --- RF-09: CAMBIAR ESTADO (APROBAR/RECHAZAR) ---
    public boolean cambiarEstadoLista(int idLista, String nuevoEstado) {
        String sql = "UPDATE Lista SET estado_lista = ? WHERE id_lista = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, nuevoEstado); // 'Aprobada' o 'Rechazada'
            ps.setInt(2, idLista);
            
            ps.executeUpdate();
            con.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al cambiar estado: " + e);
            return false;
        }
    }
    public class ResultadoVotacion {
        public String nombreLista;
        public int votos;
        public double porcentaje; // Lo calcularemos luego
    }

    // RF-17: CONTEO DE VOTOS POR LISTA
    public ArrayList<ResultadoVotacion> obtenerConteoVotos(String tituloProceso) {
        ArrayList<ResultadoVotacion> lista = new ArrayList<>();
        // Ajusta los nombres de tablas según tu BDD real. 
        // Asumo: Tabla 'Voto' tiene FK 'id_lista', Tabla 'Lista' tiene FK 'id_proceso'
        String sql = "SELECT l.nombre_lista, COUNT(v.id_voto) as total " +
                     "FROM Voto v " +
                     "JOIN Lista l ON v.id_lista = l.id_lista " +
                     "JOIN ProcesoElectoral p ON l.id_proceso = p.id_proceso " +
                     "WHERE p.titulo = ? " +
                     "GROUP BY l.nombre_lista";

        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tituloProceso);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ResultadoVotacion r = new ResultadoVotacion();
                r.nombreLista = rs.getString("nombre_lista");
                r.votos = rs.getInt("total");
                lista.add(r);
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error contando votos: " + e);
        }
        return lista;
    }

    // RF-17: CONTEO DE VOTOS NULOS
    // Asumimos que los nulos se guardan en la tabla Voto con id_lista NULL o un flag especial
    public int obtenerVotosNulos(String tituloProceso) {
        int nulos = 0;
        String sql = "SELECT COUNT(*) as total FROM Voto v " +
                     "JOIN ProcesoElectoral p ON v.id_proceso = p.id_proceso " +
                     "WHERE p.titulo = ? AND v.id_lista IS NULL"; // O v.es_nulo = 1, según tu BDD

        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tituloProceso);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nulos = rs.getInt("total");
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error contando nulos: " + e);
        }
        return nulos;
    }

    // RF-19: OBTENER FECHA CIERRE PARA VALIDAR
    public java.util.Date obtenerFechaCierre(String tituloProceso) {
        String sql = "SELECT fecha_fin_votacion FROM ProcesoElectoral WHERE titulo = ?";
        try {
            ConexionBDD conexion = new ConexionBDD();
            Connection con = conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tituloProceso);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                // Devolvemos el timestamp completo (fecha + hora)
                java.sql.Timestamp fechaFin = rs.getTimestamp("fecha_fin_votacion");
                con.close();
                return fechaFin;
            }
            con.close();
        } catch (SQLException e) {
            System.err.println("Error fecha cierre: " + e);
        }
        return null;
    }
}