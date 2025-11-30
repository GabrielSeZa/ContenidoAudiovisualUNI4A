package uni4a.modelo;

public class Investigador {

    private String nombre;
    private String institucion;
    private String especialidad;

    
    public Investigador(String nombre) {
        this(nombre, "Desconocido", "General");
    }

    
    public Investigador(String nombre, String institucion, String especialidad) {
        this.nombre = nombre;
        this.institucion = institucion;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getInstitucion() {
        return institucion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return nombre + " (" + institucion + ", " + especialidad + ")";
    }
}

