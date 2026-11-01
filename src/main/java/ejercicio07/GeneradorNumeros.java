package ejercicio07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneradorNumeros {

    private static GeneradorNumeros instancia;

    private int ultimoNumero;
    private final List<RegistroAtencion> historial;

    private GeneradorNumeros() {
        ultimoNumero = 0;
        historial = new ArrayList<>();
    }

    public static GeneradorNumeros getInstance() {
        if (instancia == null) {
            instancia = new GeneradorNumeros();
        }

        return instancia;
    }

    public int generarNumero(String terminal) {

        if (terminal == null || terminal.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La terminal debe tener un identificador."
            );
        }

        ultimoNumero++;

        RegistroAtencion registro = new RegistroAtencion(ultimoNumero, terminal);

        historial.add(registro);

        return ultimoNumero;
    }

    public int getUltimoNumero() {
        return ultimoNumero;
    }

    public List<RegistroAtencion> getHistorial() {
        return Collections.unmodifiableList(new ArrayList<>(historial));
    }
}
