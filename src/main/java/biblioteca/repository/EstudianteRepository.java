package biblioteca.repository;

import biblioteca.repository.entity.Estudiante;

import java.util.Optional;

public interface EstudianteRepository {

    Optional<Estudiante> buscarPorCedula(String cedula);
}
