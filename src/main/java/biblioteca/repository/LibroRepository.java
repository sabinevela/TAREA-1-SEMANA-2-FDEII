package biblioteca.repository;

import biblioteca.repository.entity.Libro;

import java.util.List;
import java.util.Optional;

public interface LibroRepository {

    Optional<Libro> buscarPorId(String id);

    List<Libro> listarTodos();
}
