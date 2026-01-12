package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBDD {
    
    // 1. CONFIGURACIÓN DE LA BASE DE DATOS
    // CORREGIDO: Le agregué el "?" antes de serverTimezone
    private static final String URL = "jdbc:mysql://localhost:3306/inst17_votacion?serverTimezone=UTC";
    private static final String USUARIO = "root"; 
    private static final String PASSWORD = "clientmod23"; // Tu clave correcta

    // 2. MÉTODO PARA OBTENER CONEXIÓN
    // IMPORTANTE: Lo renombré a "conectar" para solucionar tus 20 errores de compilación
    public Connection conectar() {
        Connection con = null;
        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Intentar conectar
            con = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el Driver JDBC. " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error de conexión SQL: " + e.getMessage());
            System.err.println("Verifica que XAMPP esté encendido y la BD 'inst17_votacion' exista.");
        }
        return con;
    }
}