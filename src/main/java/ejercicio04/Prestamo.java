package ejercicio04;

import java.time.LocalDate;

public class Prestamo {

    private final String idEjemplar;
    private final String idSocio;
    private final LocalDate fecha;

    public Prestamo(String idEjemplar, String idSocio, LocalDate fecha) {
        if (idEjemplar == null || idEjemplar.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador del ejemplar no puede estar vacío.");
        }

        if (idSocio == null || idSocio.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador del socio no puede estar vacío.");
        }

        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }

        this.idEjemplar = idEjemplar;
        this.idSocio = idSocio;
        this.fecha = fecha;
    }

    public String getIdEjemplar() {
        return idEjemplar;
    }

    public String getIdSocio() {
        return idSocio;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Ejemplar: " + idEjemplar
                + " | Socio: " + idSocio
                + " | Fecha: " + fecha;
    }
}
