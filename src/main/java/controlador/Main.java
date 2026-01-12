package controlador;

import modelo.BienvenidaModelo;
import vista.VistaBienvenida;

public class Main {
    
    public static void main(String[] args) {
        // 1. Instanciar el Modelo
        BienvenidaModelo mod = new BienvenidaModelo();
        
        // 2. Instanciar la Vista (Login)
        VistaBienvenida vis = new VistaBienvenida();
        
        // 3. Instanciar el Controlador (Los une)
        BienvenidaControlador ctrl = new BienvenidaControlador(vis, mod);
        
        // 4. Iniciar la aplicación
        ctrl.iniciar();
    }
}