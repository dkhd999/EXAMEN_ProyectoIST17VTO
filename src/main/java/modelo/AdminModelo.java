package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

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
    // Método para obtener las listas que están "Pendiente"
    public javax.swing.table.DefaultTableModel obtenerListasPendientes() {
    // Encabezados de la tabla visual
    String[] columnas = {"ID", "Proceso", "Nombre Lista", "Candidato", "Estado"};
    javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel(null, columnas);

    // SQL CORREGIDO:
    // 1. Usamos 'p.titulo' en lugar de nombre_proceso
    // 2. Usamos 'e.nombres' en lugar de nombre
    // 3. Mantenemos LEFT JOIN para que no se oculten datos si algo falla
    String sql = "SELECT l.id_lista, " +
             "       IFNULL(p.titulo, 'Proceso Desconocido') AS titulo_proceso, " +
             "       l.nombre_lista, " +
             "       IFNULL(e.nombres, 'Candidato Desconocido') AS nombre_estudiante, " +
             "       l.estado_lista " +
             "FROM lista l " +
             "LEFT JOIN procesoelectoral p ON l.id_proceso = p.id_proceso " +
             "LEFT JOIN estudiante e ON l.id_representante = e.id_estudiante " +
             // "WHERE l.estado_lista = 'Pendiente'" +  <-- ELIMINAMOS O COMENTAMOS ESTA LÍNEA
             "ORDER BY l.id_lista DESC"; // Ordenamos para ver las últimas primero

    modelo.ConexionBDD con = new modelo.ConexionBDD();
    
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Object[] fila = new Object[5];
            fila[0] = rs.getInt("id_lista");
            fila[1] = rs.getString("titulo_proceso");    // Corregido
            fila[2] = rs.getString("nombre_lista");
            fila[3] = rs.getString("nombre_estudiante"); // Corregido
            fila[4] = rs.getString("estado_lista");
            modeloTabla.addRow(fila);
        }
    } catch (Exception e) {
        System.out.println("ERROR AL CARGAR LISTAS: " + e);
        e.printStackTrace();
    }
    return modeloTabla;
}

    // --- RF-09: CAMBIAR ESTADO (APROBAR/RECHAZAR) ---
    public boolean cambiarEstadoLista(int idLista, String nuevoEstado) {
    // SQL simple para actualizar el estado
    String sql = "UPDATE lista SET estado_lista = ? WHERE id_lista = ?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setString(1, nuevoEstado); // Ej: "Aprobada" o "Rechazada"
        ps.setInt(2, idLista);        // El ID de la fila seleccionada
        
        int filasAfectadas = ps.executeUpdate();
        return filasAfectadas > 0; // Retorna true si se actualizó correctamente
        
    } catch (Exception e) {
        System.out.println("ERROR AL CAMBIAR ESTADO: " + e);
        return false;
    }
}

    public javax.swing.table.DefaultTableModel obtenerTodosLosEstudiantes() {
    // Columnas visuales
    String[] columnas = {"ID", "Cédula", "Nombres", "Correo", "Habilitado"};
    javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel(null, columnas);
    
    String sql = "SELECT * FROM estudiante ORDER BY nombres ASC";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        
        while (rs.next()) {
            Object[] fila = new Object[5];
            fila[0] = rs.getInt("id_estudiante");
            fila[1] = rs.getString("numero_identificacion");
            fila[2] = rs.getString("nombres");
            fila[3] = rs.getString("correo_institucional");
            
            // TRADUCCIÓN: Si es 1 mostramos "SÍ", si es 0 mostramos "NO"
            int estadoNum = rs.getInt("habilitado");
            fila[4] = (estadoNum == 1) ? "SÍ" : "NO";
            
            modeloTabla.addRow(fila);
        }
    } catch (Exception e) {
        System.out.println("Error al leer: " + e);
    }
    return modeloTabla;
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
    public javax.swing.table.DefaultTableModel obtenerTodosLosProcesos() {
    // 1. Definimos las columnas igual que en tu imagen
    String[] columnas = {"ID", "Nombre del Proceso", "Fecha", "Estado"};
    javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel(null, columnas);

    // 2. SQL: Seleccionamos ID, Titulo, Fecha Inicio y Estado
    // 'ORDER BY id_proceso DESC' pone los procesos nuevos al principio
    String sql = "SELECT id_proceso, titulo, fecha_inicio_votacion, estado " +
                 "FROM procesoelectoral " +
                 "ORDER BY id_proceso DESC";

    modelo.ConexionBDD con = new modelo.ConexionBDD();
    
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Object[] fila = new Object[4];
            fila[0] = rs.getInt("id_proceso");
            fila[1] = rs.getString("titulo");
            fila[2] = rs.getDate("fecha_inicio_votacion"); // O rs.getString si prefieres
            fila[3] = rs.getString("estado");
            modeloTabla.addRow(fila);
        }
    } catch (Exception e) {
        System.out.println("ERROR AL CARGAR PROCESOS: " + e);
        e.printStackTrace();
    }
    return modeloTabla;
    }
    public boolean crearUsuario(String cedula, String nombres, String correo, String passwordTexto) {
    
    // En el SQL usamos el 4to interrogante para la contraseña
    String sql = "INSERT INTO estudiante " +
                 "(numero_identificacion, nombres, correo_institucional, password_hash, created_at, ha_votado, habilitado) " +
                 "VALUES (?, ?, ?, ?, NOW(), 0, 1)";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setString(1, cedula);
        ps.setString(2, nombres);
        ps.setString(3, correo);
        ps.setString(4, passwordTexto); // <--- AQUÍ GUARDAMOS TU NUEVA CONTRASEÑA
        
        ps.executeUpdate();
        return true;
    } catch (Exception e) {
        System.out.println("Error al crear usuario: " + e);
        return false;
    }
}

// 2. EDITAR USUARIO EXISTENTE
public boolean editarUsuario(int id, String cedula, String nombres, String correo, String estado) {
    String sql = "UPDATE estudiante SET numero_identificacion=?, nombres=?, " +
                 "correo_institucional=?, estado=? WHERE id_estudiante=?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setString(1, cedula);
        ps.setString(2, nombres);
        ps.setString(3, correo);
        ps.setString(4, estado);
        ps.setInt(5, id);
        
        ps.executeUpdate();
        return true;
    } catch (Exception e) {
        System.out.println("Error al editar usuario: " + e);
        return false;
    }
}

// 3. ELIMINAR (LOGICO - Solo cambia estado a Inactivo)
public boolean eliminarUsuarioLogico(int id) {
   // CAMBIO: Ahora actualizamos la columna numérica
    String sql = "UPDATE estudiante SET habilitado = 0 WHERE id_estudiante = ?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setInt(1, id);
        ps.executeUpdate();
        return true;
    } catch (Exception e) {
        System.out.println("Error al inhabilitar usuario: " + e);
        return false;
        }
    }
    public javax.swing.table.DefaultTableModel buscarEstudiantesPorCriterio(String criterio) {
    String[] columnas = {"ID BDD", "Cédula", "Nombres", "Correo", "Estado", "Votó"};
    javax.swing.table.DefaultTableModel modeloTabla = new javax.swing.table.DefaultTableModel(null, columnas);

    // El truco es el LIKE y los símbolos %
    String sql = "SELECT * FROM estudiante " +
                 "WHERE numero_identificacion LIKE ? OR nombres LIKE ? " +
                 "ORDER BY nombres ASC";

    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {

        // Le decimos: Busca cualquier cosa que CONTENGA lo que escribió el usuario
        ps.setString(1, "%" + criterio + "%");
        ps.setString(2, "%" + criterio + "%");
        
        java.sql.ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Object[] fila = new Object[6];
            fila[0] = rs.getInt("id_estudiante");
            fila[1] = rs.getString("numero_identificacion");
            fila[2] = rs.getString("nombres");
            fila[3] = rs.getString("correo_institucional");
            fila[4] = rs.getString("estado");
            boolean voto = rs.getBoolean("ha_votado");
            fila[5] = voto ? "SÍ" : "NO"; 
            
            modeloTabla.addRow(fila);
        }
    } catch (Exception e) {
        System.out.println("Error al buscar: " + e);
    }
    return modeloTabla;
    }
    // Método para REACTIVAR un usuario (Poner habilitado = 1)
    public boolean habilitarUsuario(int id) {
    String sql = "UPDATE estudiante SET habilitado = 1 WHERE id_estudiante = ?";
    
    modelo.ConexionBDD con = new modelo.ConexionBDD();
    try (java.sql.Connection c = con.conectar();
         java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
        
        ps.setInt(1, id);
        ps.executeUpdate();
        return true;
    } catch (Exception e) {
        System.out.println("Error al habilitar usuario: " + e);
        return false;
    }
}
}