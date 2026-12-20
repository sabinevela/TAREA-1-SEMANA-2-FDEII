package biblioteca.repository;

import biblioteca.repository.entity.Prestamo;

import java.util.List;
import java.util.Optional;

public interface PrestamoRepository {

    Prestamo guardar(String cedula, String libroId,
                     java.time.LocalDate fechaPrestamo, java.time.LocalDate fechaLimite);

    Optional<Prestamo> buscarPorId(int id);

    List<Prestamo> buscarPorCedula(String cedula);

    long contarActivosPorCedula(String cedula);

    boolean libroPrestado(String libroId);
}
