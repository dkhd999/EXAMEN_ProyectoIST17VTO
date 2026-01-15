package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Date;
import modelo.ConexionBDD;

public class ProcesoControlador {

    // Método que devuelve: 
    // 0 = Ninguna etapa / Error
    // 1 = Etapa de Postulación
    // 2 = Etapa de Votación (LO QUE NECESITAS AHORA)
    public int verificarEtapaActual() {
        ConexionBDD objetoConexion = new ConexionBDD();
        Connection cn = objetoConexion.conectar();
        
        // Buscamos el último proceso creado
        String sql = "SELECT * FROM procesoelectoral WHERE estado = 'Activo' ORDER BY id_proceso DESC LIMIT 1";
        
        try {
            PreparedStatement pst = cn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                // Obtenemos las fechas de la BDD
                Timestamp iniPost = rs.getTimestamp("fecha_inicio_postulacion");
                Timestamp finPost = rs.getTimestamp("fecha_fin_postulacion");
                Timestamp iniVoto = rs.getTimestamp("fecha_inicio_votacion");
                Timestamp finVoto = rs.getTimestamp("fecha_fin_votacion");
                
                // Fecha actual del sistema (Tu computadora)
                Date ahora = new Date();
                
                System.out.println("--- DEPURACION CONTROLADOR ---");
                System.out.println("Hora Actual PC: " + ahora);
                System.out.println("Inicio Voto BD: " + iniVoto);
                System.out.println("Fin Voto BD:    " + finVoto);
                
                // 1. VERIFICAR VOTACIÓN (Prioridad para que puedas votar)
                // Usamos getTime() para ser milimétricamente precisos
                if (ahora.getTime() >= iniVoto.getTime() && ahora.getTime() <= finVoto.getTime()) {
                    System.out.println("RESULTADO: ESTAMOS EN VOTACIÓN");
                    return 2; 
                }
                
                // 2. VERIFICAR POSTULACIÓN
                if (ahora.getTime() >= iniPost.getTime() && ahora.getTime() <= finPost.getTime()) {
                    System.out.println("RESULTADO: ESTAMOS EN POSTULACIÓN");
                    return 1;
                }
            }
            cn.close();
        } catch (Exception e) {
            System.out.println("Error verificando etapa: " + e);
        }
        
        System.out.println("RESULTADO: NO SE DETECTO NINGUNA ETAPA (0)");
        return 0; // Si no coincide con nada
    }
}