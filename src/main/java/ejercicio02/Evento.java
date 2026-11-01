package ejercicio02;

import java.time.LocalDate;
import java.time.LocalTime;

public class Evento {

    private final LocalDate fecha;
    private final LocalTime hora;
    private final String sector;
    private final String descripcion;

    public Evento(String sector, String descripcion) {
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
        this.sector = sector;
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public String getSector() {
        return sector;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return fecha + " " + hora + " | " + sector
                + " | " + descripcion;
    }
}
