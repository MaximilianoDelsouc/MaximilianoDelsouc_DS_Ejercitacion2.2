package ejercicio08;

import java.util.List;

public class Sector {

    private final String nombre;
    private final RegistroMovimientos registro;

    public Sector(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del sector no puede estar vacío."
            );
        }

        this.nombre = nombre;
        registro = RegistroMovimientos.getInstance();
    }

    public void registrarEntrada(String codigoInsumo, int cantidad) {
        registro.registrarEntrada(codigoInsumo, cantidad, nombre);
    }

    public boolean registrarSalida(String codigoInsumo, int cantidad) {
        return registro.registrarSalida(codigoInsumo, cantidad, nombre);
    }

    public int consultarSaldo(String codigoInsumo) {
        return registro.calcularSaldo(codigoInsumo);
    }

    public List<MovimientoInsumo> consultarHistorial() {
        return registro.getHistorialCompleto();
    }

    public List<MovimientoInsumo> consultarMovimientosPorInsumo(
            String codigoInsumo) {
        return registro.filtrarPorInsumo(codigoInsumo);
    }

    public List<MovimientoInsumo> consultarMovimientosPorSector(
            String sector) {
        return registro.filtrarPorSector(sector);
    }
}
