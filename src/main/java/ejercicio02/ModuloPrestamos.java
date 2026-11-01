package ejercicio02;

public class ModuloPrestamos {

    public void realizarPrestamo() {
        RegistroActividades registro
                = RegistroActividades.getInstance();

        registro.registrarActividad(
                "Préstamos",
                "Se registró un préstamo."
        );
    }
}
