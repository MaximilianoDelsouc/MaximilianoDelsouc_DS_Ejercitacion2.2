package ejercicio02;

public class ModuloAtencionSocios {

    public void registrarSocio() {
        RegistroActividades registro
                = RegistroActividades.getInstance();

        registro.registrarActividad(
                "Atención a socios",
                "Se registró un nuevo socio."
        );
    }
}
