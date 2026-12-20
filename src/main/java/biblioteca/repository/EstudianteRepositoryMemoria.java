package biblioteca.repository;

import biblioteca.repository.entity.Estudiante;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class EstudianteRepositoryMemoria implements EstudianteRepository {

    private final Map<String, Estudiante> estudiantes = new HashMap<>();

    public EstudianteRepositoryMemoria() {
        agregar(new Estudiante("1700000001", "Fernández Jumbo Dany Jhoel"));
        agregar(new Estudiante("1700000002", "Vela Bermeo Francis Sabine"));
        agregar(new Estudiante("1700000003", "Pérez Loor Ana María"));
    }

    private void agregar(Estudiante estudiante) {
        estudiantes.put(estudiante.getCedula(), estudiante);
    }

    @Override
    public Optional<Estudiante> buscarPorCedula(String cedula) {
        return Optional.ofNullable(estudiantes.get(cedula));
    }
}
