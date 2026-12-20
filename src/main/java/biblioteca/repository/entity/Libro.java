package biblioteca.repository.entity;

public class Libro {

    private final String id;
    private final String titulo;
    private final String autor;

    public Libro(String id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return id + " - " + titulo + " (" + autor + ")";
    }
}
