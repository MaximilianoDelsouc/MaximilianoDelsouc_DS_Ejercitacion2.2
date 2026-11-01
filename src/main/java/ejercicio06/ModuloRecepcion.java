package ejercicio06;

import java.time.LocalTime;

public class ModuloRecepcion {

    private final ConfiguracionHospital configuracion;

    public ModuloRecepcion() {
        configuracion = ConfiguracionHospital.getInstance();
    }

    public void cambiarNombreHospital(String nombre) {
        configuracion.setNombreHospital(nombre);
    }

    public void cambiarHorario(LocalTime apertura, LocalTime cierre) {
        configuracion.setHorarioApertura(apertura);
        configuracion.setHorarioCierre(cierre);
    }

    public void mostrarConfiguracion() {
        System.out.println("Hospital: "
                + configuracion.getNombreHospital());
        System.out.println("Apertura: "
                + configuracion.getHorarioApertura());
        System.out.println("Cierre: "
                + configuracion.getHorarioCierre());
        System.out.println("Duración de turnos: "
                + configuracion.getDuracionTurnos() + " minutos");
    }
}
