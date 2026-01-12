package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.BienvenidaModelo;
import vista.VistaBienvenida;
import vista.VistaAdmin;
import vista.VistaEstudiante;
// Importa aquí tu vista de estudiante si la tienes, ej:
// import vista.VistaPostulacion; 

public class BienvenidaControlador implements ActionListener {

    private final VistaBienvenida vista;
    private final BienvenidaModelo modelo;

    public BienvenidaControlador(VistaBienvenida vista, BienvenidaModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        
        // ESTA LÍNEA ES VITAL: Conecta el botón de la vista con este controlador
        this.vista.getBtnIniciar().addActionListener(this);
    }

    public void iniciar() {
        vista.setTitle("Login Sistema de Votación");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnIniciar()) {
            validarLogin();
        }
    }

    private void validarLogin() {
        String usuario = vista.getTxtUsuario().getText().trim();
        // Obtener contraseña de forma segura y quitar espacios
        String password = new String(vista.getPasswordContrasenia().getPassword()).trim();

        System.out.println("--- DEPURACIÓN ---");
        System.out.println("Usuario ingresado: [" + usuario + "]");
        System.out.println("Password ingresado: [" + password + "]");

        // 1. VALIDAR SI ES ADMIN
        if (modelo.validarAdministrador(usuario, password)) {
            System.out.println("RESULTADO: Es Administrador. Abriendo VistaAdmin...");
            
            vista.dispose(); // Cierra el login
            
            // Abrir Admin
            VistaAdmin vAdmin = new VistaAdmin();
            AdminControlador cAdmin = new AdminControlador(vAdmin);
            cAdmin.iniciar();
            
        } 
        // 2. VALIDAR SI ES ESTUDIANTE
        else if (modelo.validarEstudiante(usuario, password)) {
            System.out.println("RESULTADO: Es Estudiante.");
            ingresarComoEstudiante(usuario);
        } 
        // 3. DATOS INCORRECTOS
        else {
            System.out.println("RESULTADO: Credenciales incorrectas.");
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos.");
        }
    }

    private void ingresarComoEstudiante(String usuario) {
        // 1. Verificar etapa
        int etapa = modelo.verificarEtapa();
        System.out.println("Etapa actual detectada: " + etapa);

        if (etapa == 1) {
            // --- ETAPA DE POSTULACIÓN ---
            
            // Buscamos el ID usando el usuario (que es el correo)
            int idEstudiante = modelo.obtenerIdEstudiante(usuario);
            
            // IMPRIMIR PARA VER SI LO ENCUENTRA
            System.out.println("ID Estudiante encontrado: " + idEstudiante);

            if (idEstudiante != -1) {
                System.out.println("Abriendo ventana de Postulación..."); // Depuración
                vista.dispose(); 
                
                // Asegúrate de pasar el ID al constructor
                vista.VistaPostulacion vPost = new vista.VistaPostulacion(idEstudiante);
                vPost.setVisible(true);
            } else {
                System.out.println("ERROR: No se encontró el estudiante en la BD con ese correo.");
                JOptionPane.showMessageDialog(vista, "Error: No se pudo obtener tu información de estudiante.");
            }
            
        } else if (etapa == 2) {
            // --- VOTACIÓN ---
            vista.dispose();
            
            // Verificamos si ya votó
            if (modelo.yaVoto(usuario)) {
                 JOptionPane.showMessageDialog(null, "Usted YA ha ejercido su voto. No puede ingresar nuevamente.");
                 // Opcional: Volver a mostrar login
            } else {
                 // ¡¡¡AQUÍ ESTÁ LA MAGIA!!!
                 // Creamos la vista pasándole el usuario (cédula)
                 VistaEstudiante vEst = new VistaEstudiante(usuario);
                 vEst.setVisible(true);
            }

        } else {
            // --- NINGUNA ETAPA ---
            JOptionPane.showMessageDialog(vista, 
                "Bienvenido. Actualmente NO hay un proceso de votación activo.\n" +
                "Verifique las fechas del proceso.");
        }
    }
}