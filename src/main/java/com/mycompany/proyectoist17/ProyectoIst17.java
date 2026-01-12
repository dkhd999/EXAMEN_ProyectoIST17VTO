package com.mycompany.proyectoist17; // Asegúrate que este sea el nombre de tu paquete principal

// Importamos las clases de tus otros paquetes
import controlador.BienvenidaControlador;
import modelo.BienvenidaModelo;
import vista.VistaBienvenida;
import javax.swing.UIManager;

public class ProyectoIst17 {

    public static void main(String[] args) {
        
        // --- 1. MEJORA VISUAL (OPCIONAL PERO RECOMENDADO) ---
        // Esto hace que la ventana se vea como el Sistema Operativo (Windows/Linux)
        // en lugar del diseño "Metal" antiguo de Java.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("No se pudo cargar el diseño del sistema, usando el defecto.");
        }

        // --- 2. INSTANCIAR LOS COMPONENTES DEL MVC ---
        
        // A. Creamos la VISTA (La pantalla de Login/Bienvenida)
        // Todavía es invisible hasta que el controlador diga lo contrario.
        VistaBienvenida vista = new VistaBienvenida();

        // B. Creamos el MODELO (La lógica de conexión a BD)
        BienvenidaModelo modelo = new BienvenidaModelo();

        // C. Creamos el CONTROLADOR
        // Aquí es donde ocurre la MAGIA: Conectamos la Vista con el Modelo.
        // Le pasamos los objetos 'vista' y 'modelo' que acabamos de crear.
        BienvenidaControlador controlador = new BienvenidaControlador(vista, modelo);

        // --- 3. INICIAR LA APLICACIÓN ---
        // Llamamos al método iniciar() que creamos en el controlador
        // para configurar los títulos, posiciones y hacer visible la ventana.
        controlador.iniciar();
    }
}