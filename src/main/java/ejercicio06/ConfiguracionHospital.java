package ejercicio06;

import java.time.LocalTime;

public class ConfiguracionHospital {

    private static ConfiguracionHospital instancia;
    private static int cantidadInstancias = 0;

    private String nombreHospital;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private int duracionTurnos;

    // Constructor privado: impide crear instancias desde otras clases.
    private ConfiguracionHospital() {
        nombreHospital = "Hospital General";
        horarioApertura = LocalTime.of(8, 0);
        horarioCierre = LocalTime.of(18, 0);
        duracionTurnos = 30;
        cantidadInstancias++;
    }

    // Inicialización diferida.
    public static ConfiguracionHospital getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracionHospital();
        }

        return instancia;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public void setNombreHospital(String nombreHospital) {
        if (nombreHospital == null || nombreHospital.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del hospital no puede estar vacío."
            );
        }

        this.nombreHospital = nombreHospital;
    }

    public LocalTime getHorarioApertura() {
        return horarioApertura;
    }

    public void setHorarioApertura(LocalTime horarioApertura) {
        if (horarioApertura == null) {
            throw new IllegalArgumentException(
                    "El horario de apertura no puede ser nulo."
            );
        }

        if (!horarioApertura.isBefore(horarioCierre)) {
            throw new IllegalArgumentException(
                    "La apertura debe ser anterior al cierre."
            );
        }

        this.horarioApertura = horarioApertura;
    }

    public LocalTime getHorarioCierre() {
        return horarioCierre;
    }

    public void setHorarioCierre(LocalTime horarioCierre) {
        if (horarioCierre == null) {
            throw new IllegalArgumentException(
                    "El horario de cierre no puede ser nulo."
            );
        }

        if (!horarioCierre.isAfter(horarioApertura)) {
            throw new IllegalArgumentException(
                    "El cierre debe ser posterior a la apertura."
            );
        }

        this.horarioCierre = horarioCierre;
    }

    public int getDuracionTurnos() {
        return duracionTurnos;
    }

    public void setDuracionTurnos(int duracionTurnos) {
        if (duracionTurnos <= 0) {
            throw new IllegalArgumentException(
                    "La duración de los turnos debe ser positiva."
            );
        }

        this.duracionTurnos = duracionTurnos;
    }

    public static int getCantidadInstancias() {
        return cantidadInstancias;
    }
}
