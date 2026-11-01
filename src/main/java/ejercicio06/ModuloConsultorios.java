package ejercicio06;

public class ModuloConsultorios {

    private final ConfiguracionHospital configuracion;

    public ModuloConsultorios() {
        configuracion = ConfiguracionHospital.getInstance();
    }

    public void cambiarDuracionTurnos(int minutos) {
        configuracion.setDuracionTurnos(minutos);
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
