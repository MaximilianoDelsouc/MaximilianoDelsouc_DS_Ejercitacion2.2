package ejercicio02;

public class ModuloDevoluciones {

    public void realizarDevolucion() {
        RegistroActividades registro
                = RegistroActividades.getInstance();

        registro.registrarActividad(
                "Devoluciones",
                "Se registró una devolución."
        );
    }
}
