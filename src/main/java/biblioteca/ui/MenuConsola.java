package biblioteca.ui;

import biblioteca.repository.entity.Libro;
import biblioteca.repository.entity.Prestamo;
import biblioteca.service.PrestamoService;
import biblioteca.service.ReglaNegocioException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MenuConsola {

    private final PrestamoService servicio;
    private final Scanner scanner = new Scanner(System.in);

    public MenuConsola(PrestamoService servicio) {
        this.servicio = servicio;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            try {
                switch (opcion) {
                    case 1 -> registrarPrestamo();
                    case 2 -> registrarDevolucion();
                    case 3 -> calcularMulta();
                    case 4 -> consultarHistorial();
                    case 5 -> listarLibros();
                    case 0 -> System.out.println("Hasta luego.");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (ReglaNegocioException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("=== BIBLIOTECA - GESTIÓN DE PRÉSTAMOS ===");
        System.out.println("1. Registrar préstamo");
        System.out.println("2. Registrar devolución");
        System.out.println("3. Calcular multa de un préstamo");
        System.out.println("4. Consultar historial por cédula");
        System.out.println("5. Listar libros");
        System.out.println("0. Salir");
    }

    private void registrarPrestamo() {
        String cedula = leerTexto("Cédula del estudiante: ");
        String libroId = leerTexto("Código del libro: ");
        Prestamo p = servicio.registrarPrestamo(cedula, libroId);
        System.out.println("Préstamo #" + p.getId() + " registrado. Fecha límite de devolución: " + p.getFechaLimite());
    }

    private void registrarDevolucion() {
        int id = leerEntero("Número de préstamo: ");
        Prestamo p = servicio.registrarDevolucion(id);
        BigDecimal multa = servicio.calcularMulta(id);
        System.out.println("Devolución registrada el " + p.getFechaDevolucion() + ". Multa: USD " + multa);
    }

    private void calcularMulta() {
        int id = leerEntero("Número de préstamo: ");
        System.out.println("Multa: USD " + servicio.calcularMulta(id));
    }

    private void consultarHistorial() {
        String cedula = leerTexto("Cédula del estudiante: ");
        List<Prestamo> historial = servicio.consultarHistorial(cedula);
        if (historial.isEmpty()) {
            System.out.println("No hay préstamos registrados para la cédula " + cedula + ".");
            return;
        }
        System.out.printf("%-4s %-30s %-12s %-12s %-12s %-8s%n",
                "ID", "Libro", "Préstamo", "Límite", "Devolución", "Multa");
        for (Prestamo p : historial) {
            System.out.printf("%-4d %-30s %-12s %-12s %-12s %-8s%n",
                    p.getId(),
                    servicio.tituloLibro(p.getLibroId()),
                    p.getFechaPrestamo(),
                    p.getFechaLimite(),
                    p.isActivo() ? "ACTIVO" : p.getFechaDevolucion(),
                    servicio.calcularMulta(p.getId()));
        }
    }

    private void listarLibros() {
        for (Libro l : servicio.listarLibros()) {
            System.out.println(l);
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
