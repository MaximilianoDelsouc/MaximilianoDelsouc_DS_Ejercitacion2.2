package ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;

public class Turno {

    private final String idPaciente;
    private final String profesional;
    private final LocalDate fecha;
    private final LocalTime horario;

    public Turno(String idPaciente, String profesional,
            LocalDate fecha, LocalTime horario) {

        if (idPaciente == null || idPaciente.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El paciente debe tener un identificador."
            );
        }

        if (profesional == null || profesional.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El profesional no puede estar vacío."
            );
        }

        if (fecha == null || horario == null) {
            throw new IllegalArgumentException(
                    "La fecha y el horario son obligatorios."
            );
        }

        this.idPaciente = idPaciente;
        this.profesional = profesional;
        this.fecha = fecha;
        this.horario = horario;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public String getProfesional() {
        return profesional;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return "Paciente: " + idPaciente
                + " | Profesional: " + profesional
                + " | Fecha: " + fecha
                + " | Horario: " + horario;
    }
}
