package biblioteca.repository.entity;

import java.time.LocalDate;

public class Prestamo {

    private final int id;
    private final String cedula;
    private final String libroId;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaLimite;
    private LocalDate fechaDevolucion;

    public Prestamo(int id, String cedula, String libroId,
                    LocalDate fechaPrestamo, LocalDate fechaLimite) {
        this.id = id;
        this.cedula = cedula;
        this.libroId = libroId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
    }

    public int getId() {
        return id;
    }

    public String getCedula() {
        return cedula;
    }

    public String getLibroId() {
        return libroId;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public boolean isActivo() {
        return fechaDevolucion == null;
    }
}
