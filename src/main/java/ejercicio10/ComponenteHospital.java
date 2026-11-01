package ejercicio10;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

public class ComponenteHospital {

    private final String nombre;
    private final AdministradorTurnos administrador;

    public ComponenteHospital(String nombre) {
        this.nombre = nombre;
        administrador = AdministradorTurnos.getInstance();
    }

    public boolean solicitarTurno(
            String idPaciente,
            String profesional,
            LocalDate fecha,
            LocalTime horario) {

        return administrador.reservarTurno(
                idPaciente, profesional, fecha, horario
        );
    }

    public boolean cancelarTurno(
            String profesional,
            LocalDate fecha,
            LocalTime horario) {

        return administrador.cancelarTurno(
                profesional, fecha, horario
        );
    }

    public void mostrarAgenda(String profesional, LocalDate fecha) {

        System.out.println("\nAgenda consultada desde " + nombre);

        Map<LocalTime, Turno> agenda
                = administrador.consultarAgenda(profesional, fecha);

        if (agenda.isEmpty()) {
            System.out.println("No hay horarios cargados.");
            return;
        }

        for (Map.Entry<LocalTime, Turno> entrada : agenda.entrySet()) {

            System.out.print(entrada.getKey() + " - ");

            if (entrada.getValue() == null) {
                System.out.println("Disponible");
            } else {
                System.out.println(
                        "Reservado por "
                        + entrada.getValue().getIdPaciente()
                );
            }
        }
    }
}
