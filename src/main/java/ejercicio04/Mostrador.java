package ejercicio04;

import java.time.LocalDate;
import java.util.List;

public class Mostrador {

    private final AdministradorPrestamos administrador;

    public Mostrador() {
        administrador = AdministradorPrestamos.getInstance();
    }

    public boolean prestarEjemplar(String idEjemplar, String idSocio) {
        return administrador.registrarPrestamo(
                idEjemplar, idSocio, LocalDate.now()
        );
    }

    public boolean devolverEjemplar(String idEjemplar) {
        return administrador.registrarDevolucion(idEjemplar);
    }

    public List<Prestamo> consultarPrestamosSocio(String idSocio) {
        return administrador.consultarPrestamosPorSocio(idSocio);
    }
}
