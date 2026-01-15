package modelo;

import java.util.Date;

public class ProcesoElectoralModelo {
    private int id;
    private String titulo;
    private Date inicioPostulacion;
    private Date finPostulacion;
    private Date inicioVotacion;
    private Date finVotacion;

    // Constructor vacío
    public ProcesoElectoralModelo() {
    }

    // Constructor con datos
    public ProcesoElectoralModelo(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    // Getters y Setters necesarios
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Date getInicioPostulacion() { return inicioPostulacion; }
    public void setInicioPostulacion(Date inicioPostulacion) { this.inicioPostulacion = inicioPostulacion; }

    public Date getFinPostulacion() { return finPostulacion; }
    public void setFinPostulacion(Date finPostulacion) { this.finPostulacion = finPostulacion; }

    public Date getInicioVotacion() { return inicioVotacion; }
    public void setInicioVotacion(Date inicioVotacion) { this.inicioVotacion = inicioVotacion; }

    public Date getFinVotacion() { return finVotacion; }
    public void setFinVotacion(Date finVotacion) { this.finVotacion = finVotacion; }

    // IMPORTANTE: Esto hace que en el Combo Box se vea el nombre y no códigos raros
    @Override
    public String toString() {
        return titulo;
    }
}