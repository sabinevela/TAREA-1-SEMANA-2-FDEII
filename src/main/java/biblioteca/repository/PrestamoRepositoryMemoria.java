package biblioteca.repository;

import biblioteca.repository.entity.Prestamo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PrestamoRepositoryMemoria implements PrestamoRepository {

    private final List<Prestamo> prestamos = new ArrayList<>();
    private int siguienteId = 1;

    public PrestamoRepositoryMemoria() {
        // Dato de ejemplo: préstamo vencido hace 5 días para probar el cálculo de multas
        LocalDate hoy = LocalDate.now();
        guardar("1700000003", "L005", hoy.minusDays(12), hoy.minusDays(5));
    }

    @Override
    public Prestamo guardar(String cedula, String libroId,
                            LocalDate fechaPrestamo, LocalDate fechaLimite) {
        Prestamo prestamo = new Prestamo(siguienteId++, cedula, libroId, fechaPrestamo, fechaLimite);
        prestamos.add(prestamo);
        return prestamo;
    }

    @Override
    public Optional<Prestamo> buscarPorId(int id) {
        return prestamos.stream().filter(p -> p.getId() == id).findFirst();
    }

    @Override
    public List<Prestamo> buscarPorCedula(String cedula) {
        return prestamos.stream().filter(p -> p.getCedula().equals(cedula)).toList();
    }

    @Override
    public long contarActivosPorCedula(String cedula) {
        return prestamos.stream().filter(p -> p.getCedula().equals(cedula) && p.isActivo()).count();
    }

    @Override
    public boolean libroPrestado(String libroId) {
        return prestamos.stream().anyMatch(p -> p.getLibroId().equals(libroId) && p.isActivo());
    }
}
