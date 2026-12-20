package biblioteca.repository.entity;

public class Estudiante {

    private final String cedula;
    private final String apellidosNombres;

    public Estudiante(String cedula, String apellidosNombres) {
        this.cedula = cedula;
        this.apellidosNombres = apellidosNombres;
    }

    public String getCedula() {
        return cedula;
    }

    public String getApellidosNombres() {
        return apellidosNombres;
    }
}
