package biblioteca.service;

import biblioteca.repository.EstudianteRepository;
import biblioteca.repository.LibroRepository;
import biblioteca.repository.PrestamoRepository;
import biblioteca.repository.entity.Libro;
import biblioteca.repository.entity.Prestamo;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PrestamoService {

    public static final int MAX_PRESTAMOS_ACTIVOS = 3;
    public static final int DIAS_PRESTAMO = 7;
    public static final BigDecimal MULTA_POR_DIA = new BigDecimal("0.50");

    private final PrestamoRepository prestamoRepository;
    private final EstudianteRepository estudianteRepository;
    private final LibroRepository libroRepository;
    private final Clock reloj;

    public PrestamoService(PrestamoRepository prestamoRepository,
                           EstudianteRepository estudianteRepository,
                           LibroRepository libroRepository,
                           Clock reloj) {
        this.prestamoRepository = prestamoRepository;
        this.estudianteRepository = estudianteRepository;
        this.libroRepository = libroRepository;
        this.reloj = reloj;
    }

    // (a) Registrar préstamo verificando máximo 3 préstamos activos
    public Prestamo registrarPrestamo(String cedula, String libroId) {
        if (cedula == null || cedula.isBlank()) {
            throw new ReglaNegocioException("La cédula es obligatoria.");
        }
        if (libroId == null || libroId.isBlank()) {
            throw new ReglaNegocioException("El código del libro es obligatorio.");
        }
        estudianteRepository.buscarPorCedula(cedula)
                .orElseThrow(() -> new ReglaNegocioException("No existe un estudiante con la cédula " + cedula + "."));
        libroRepository.buscarPorId(libroId)
                .orElseThrow(() -> new ReglaNegocioException("No existe un libro con el código " + libroId + "."));

        if (prestamoRepository.contarActivosPorCedula(cedula) >= MAX_PRESTAMOS_ACTIVOS) {
            throw new ReglaNegocioException("El estudiante ya tiene " + MAX_PRESTAMOS_ACTIVOS
                    + " préstamos activos. No puede solicitar más.");
        }
        if (prestamoRepository.libroPrestado(libroId)) {
            throw new ReglaNegocioException("El libro " + libroId + " se encuentra prestado actualmente.");
        }

        LocalDate hoy = LocalDate.now(reloj);
        return prestamoRepository.guardar(cedula, libroId, hoy, hoy.plusDays(DIAS_PRESTAMO));
    }

    // Registrar devolución (cierra el préstamo con la fecha actual)
    public Prestamo registrarDevolucion(int prestamoId) {
        Prestamo prestamo = obtenerPrestamo(prestamoId);
        if (!prestamo.isActivo()) {
            throw new ReglaNegocioException("El préstamo " + prestamoId + " ya fue devuelto.");
        }
        prestamo.setFechaDevolucion(LocalDate.now(reloj));
        return prestamo;
    }

    // (b) Multa: 0.50 USD por cada día de atraso
    public BigDecimal calcularMulta(int prestamoId) {
        Prestamo prestamo = obtenerPrestamo(prestamoId);
        LocalDate fechaReferencia = prestamo.isActivo() ? LocalDate.now(reloj) : prestamo.getFechaDevolucion();
        long diasAtraso = ChronoUnit.DAYS.between(prestamo.getFechaLimite(), fechaReferencia);
        if (diasAtraso <= 0) {
            return BigDecimal.ZERO.setScale(2);
        }
        return MULTA_POR_DIA.multiply(BigDecimal.valueOf(diasAtraso));
    }

    // (c) Historial de préstamos por número de cédula
    public List<Prestamo> consultarHistorial(String cedula) {
        if (cedula == null || cedula.isBlank()) {
            throw new ReglaNegocioException("La cédula es obligatoria.");
        }
        return prestamoRepository.buscarPorCedula(cedula);
    }

    public List<Libro> listarLibros() {
        return libroRepository.listarTodos();
    }

    public String tituloLibro(String libroId) {
        return libroRepository.buscarPorId(libroId).map(Libro::getTitulo).orElse("(desconocido)");
    }

    private Prestamo obtenerPrestamo(int prestamoId) {
        return prestamoRepository.buscarPorId(prestamoId)
                .orElseThrow(() -> new ReglaNegocioException("No existe el préstamo " + prestamoId + "."));
    }
}
