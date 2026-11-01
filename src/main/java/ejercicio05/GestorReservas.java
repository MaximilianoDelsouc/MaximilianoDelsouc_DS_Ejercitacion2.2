package ejercicio05;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class GestorReservas {

    private static final int CAPACIDAD_MAXIMA = 10;
    
    private final Set<String> reservas = new HashSet<>();
    
    private GestorReservas() {
    }
    
    private static class SingletonHolder {

        private static final GestorReservas INSTANCIA
                = new GestorReservas();
    }
    
    public static GestorReservas getInstance() {
        return SingletonHolder.INSTANCIA;
    }
    
    public synchronized boolean reservar(String idSocio) {

        if (idSocio == null || idSocio.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El identificador del socio no puede estar vacío."
            );
        }
        
        if (reservas.contains(idSocio)) {
            return false;
        }
        
        if (reservas.size() >= CAPACIDAD_MAXIMA) {
            return false;
        }
        
        reservas.add(idSocio);

        return true;
    }
    
    public synchronized boolean cancelarReserva(String idSocio) {

        if (idSocio == null || idSocio.trim().isEmpty()) {
            return false;
        }
        
        return reservas.remove(idSocio);
    }
    
    public synchronized Set<String> getReservasActivas() {

        return Collections.unmodifiableSet(
                new HashSet<>(reservas)
        );
    }
    
    public synchronized int getLugaresDisponibles() {

        return CAPACIDAD_MAXIMA - reservas.size();
    }
    
    public synchronized int getCantidadReservas() {

        return reservas.size();
    }
}
