package ejercicio02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroActividades {
    
    private static final RegistroActividades instancia
            = new RegistroActividades();
    
    private final List<Evento> eventos = new ArrayList<>();
    
    private RegistroActividades() {
    }
    
    public static RegistroActividades getInstance() {
        return instancia;
    }
    
    public void registrarActividad(String sector, String descripcion) {
        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El sector no puede estar vacío."
            );
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripción no puede estar vacía."
            );
        }

        eventos.add(new Evento(sector, descripcion));
    }
    
    public List<Evento> getHistorial() {
        return Collections.unmodifiableList(
                new ArrayList<>(eventos)
        );
    }
    
    public List<Evento> filtrarPorSector(String sector) {
        List<Evento> resultado = new ArrayList<>();

        for (Evento evento : eventos) {
            if (evento.getSector().equalsIgnoreCase(sector)) {
                resultado.add(evento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }
    
    public int getCantidadEventos() {
        return eventos.size();
    }
}
