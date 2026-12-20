package biblioteca.repository;

import biblioteca.repository.entity.Libro;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LibroRepositoryMemoria implements LibroRepository {

    private final Map<String, Libro> libros = new LinkedHashMap<>();

    public LibroRepositoryMemoria() {
        agregar(new Libro("L001", "Clean Code", "Robert C. Martin"));
        agregar(new Libro("L002", "Patrones de Diseño", "Erich Gamma"));
        agregar(new Libro("L003", "Ingeniería de Software", "Ian Sommerville"));
        agregar(new Libro("L004", "Arquitectura Limpia", "Robert C. Martin"));
        agregar(new Libro("L005", "Refactoring", "Martin Fowler"));
        agregar(new Libro("L006", "Estructuras de Datos en Java", "Mark Allen Weiss"));
    }

    private void agregar(Libro libro) {
        libros.put(libro.getId(), libro);
    }

    @Override
    public Optional<Libro> buscarPorId(String id) {
        return Optional.ofNullable(libros.get(id));
    }

    @Override
    public List<Libro> listarTodos() {
        return new ArrayList<>(libros.values());
    }
}
