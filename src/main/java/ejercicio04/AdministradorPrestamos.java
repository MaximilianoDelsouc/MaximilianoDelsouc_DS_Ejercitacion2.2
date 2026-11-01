package ejercicio04;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdministradorPrestamos {

    private static final AdministradorPrestamos instancia
            = new AdministradorPrestamos();

    private final Map<String, Prestamo> prestamosActivos = new HashMap<>();

    private AdministradorPrestamos() {
    }

    public static AdministradorPrestamos getInstance() {
        return instancia;
    }

    public boolean registrarPrestamo(String idEjemplar, String idSocio,
            java.time.LocalDate fecha) {

        Prestamo nuevoPrestamo = new Prestamo(idEjemplar, idSocio, fecha);
        
        if (prestamosActivos.containsKey(idEjemplar)) {
            return false;
        }

        prestamosActivos.put(idEjemplar, nuevoPrestamo);
        return true;
    }

    public boolean registrarDevolucion(String idEjemplar) {
        
        return prestamosActivos.remove(idEjemplar) != null;
    }

    public List<Prestamo> consultarPrestamosPorSocio(String idSocio) {

        List<Prestamo> resultado = new ArrayList<>();

        for (Prestamo prestamo : prestamosActivos.values()) {
            if (prestamo.getIdSocio().equals(idSocio)) {
                resultado.add(prestamo);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public int getCantidadPrestamosActivos() {
        return prestamosActivos.size();
    }
}
