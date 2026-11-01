package ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdministradorTurnos {

    private static class SingletonHolder {

        private static final AdministradorTurnos INSTANCIA = new AdministradorTurnos();
    }

    // Profesional -> Fecha -> Horario -> Turno
    // Si el valor es null, el horario está disponible.
    private final Map<String, Map<LocalDate, Map<LocalTime, Turno>>> agenda;

    private AdministradorTurnos() {
        agenda = new HashMap<>();
    }

    public static AdministradorTurnos getInstance() {
        return SingletonHolder.INSTANCIA;
    }

    public synchronized void cargarHorarios(
            String profesional,
            LocalDate fecha,
            List<LocalTime> horarios) {

        if (profesional == null || profesional.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El profesional no puede estar vacío."
            );
        }

        if (fecha == null || horarios == null || horarios.isEmpty()) {
            throw new IllegalArgumentException(
                    "La fecha y los horarios son obligatorios."
            );
        }

        Map<LocalDate, Map<LocalTime, Turno>> agendaProfesional
                = agenda.computeIfAbsent(profesional, k -> new HashMap<>());

        Map<LocalTime, Turno> agendaFecha
                = agendaProfesional.computeIfAbsent(fecha, k -> new HashMap<>());

        for (LocalTime horario : horarios) {

            if (horario == null) {
                throw new IllegalArgumentException(
                        "Los horarios no pueden ser nulos."
                );
            }

            // No sobrescribe un turno que ya estuviera reservado.
            agendaFecha.putIfAbsent(horario, null);
        }
    }

    public synchronized boolean reservarTurno(
            String idPaciente,
            String profesional,
            LocalDate fecha,
            LocalTime horario) {

        // El constructor valida los datos del turno.
        Turno nuevoTurno = new Turno(
                idPaciente, profesional, fecha, horario
        );

        Map<LocalDate, Map<LocalTime, Turno>> agendaProfesional
                = agenda.get(profesional);

        if (agendaProfesional == null) {
            return false;
        }

        Map<LocalTime, Turno> agendaFecha
                = agendaProfesional.get(fecha);

        if (agendaFecha == null) {
            return false;
        }

        // Comprueba que el horario exista en la agenda.
        if (!agendaFecha.containsKey(horario)) {
            return false;
        }

        // Si el valor no es null, ya existe una reserva.
        if (agendaFecha.get(horario) != null) {
            return false;
        }

        // La comprobación y la asignación se realizan dentro
        // del mismo método synchronized.
        agendaFecha.put(horario, nuevoTurno);

        return true;
    }

    public synchronized boolean cancelarTurno(
            String profesional,
            LocalDate fecha,
            LocalTime horario) {

        Map<LocalDate, Map<LocalTime, Turno>> agendaProfesional
                = agenda.get(profesional);

        if (agendaProfesional == null) {
            return false;
        }

        Map<LocalTime, Turno> agendaFecha
                = agendaProfesional.get(fecha);

        if (agendaFecha == null || !agendaFecha.containsKey(horario)) {
            return false;
        }

        // Si no existe una reserva, no se modifica la agenda.
        if (agendaFecha.get(horario) == null) {
            return false;
        }

        // Al asignar null, el horario vuelve a estar disponible.
        agendaFecha.put(horario, null);

        return true;
    }

    public synchronized Map<LocalTime, Turno> consultarAgenda(
            String profesional,
            LocalDate fecha) {

        Map<LocalDate, Map<LocalTime, Turno>> agendaProfesional
                = agenda.get(profesional);

        if (agendaProfesional == null
                || agendaProfesional.get(fecha) == null) {
            return Collections.emptyMap();
        }

        // Se devuelve una copia para proteger la agenda original.
        return Collections.unmodifiableMap(
                new HashMap<>(agendaProfesional.get(fecha))
        );
    }

    public synchronized List<Turno> consultarTurnosReservados(
            String profesional,
            LocalDate fecha) {

        Map<LocalDate, Map<LocalTime, Turno>> agendaProfesional
                = agenda.get(profesional);

        if (agendaProfesional == null
                || agendaProfesional.get(fecha) == null) {
            return Collections.emptyList();
        }

        List<Turno> resultado = new ArrayList<>();

        for (Turno turno : agendaProfesional.get(fecha).values()) {
            if (turno != null) {
                resultado.add(turno);
            }
        }

        return Collections.unmodifiableList(resultado);
    }
}
