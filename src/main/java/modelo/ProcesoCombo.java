package modelo;

public class ProcesoCombo {
    private int id;
    private String nombre;

    public ProcesoCombo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    // Este método es MÁGICO: Es lo que el ComboBox muestra al usuario
    @Override
    public String toString() {
        return nombre;
    }
}