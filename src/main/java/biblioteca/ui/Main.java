package biblioteca.ui;

import biblioteca.repository.EstudianteRepositoryMemoria;
import biblioteca.repository.LibroRepositoryMemoria;
import biblioteca.repository.PrestamoRepositoryMemoria;
import biblioteca.service.PrestamoService;

import java.time.Clock;

public class Main {

    public static void main(String[] args) {
        PrestamoService servicio = new PrestamoService(
                new PrestamoRepositoryMemoria(),
                new EstudianteRepositoryMemoria(),
                new LibroRepositoryMemoria(),
                Clock.systemDefaultZone());
        new MenuConsola(servicio).iniciar();
    }
}
