package ejercicio08;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroMovimientos {

    private static final RegistroMovimientos instancia = new RegistroMovimientos();

    private final List<MovimientoInsumo> movimientos;

    private RegistroMovimientos() {
        movimientos = new ArrayList<>();
    }

    public static RegistroMovimientos getInstance() {
        return instancia;
    }

    public boolean registrarEntrada(String codigoInsumo, int cantidad,
            String sector) {

        MovimientoInsumo movimiento = new MovimientoInsumo(
                codigoInsumo,
                "ENTRADA",
                cantidad,
                sector,
                LocalDate.now()
        );

        movimientos.add(movimiento);
        return true;
    }

    public boolean registrarSalida(String codigoInsumo, int cantidad,
            String sector) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser positiva."
            );
        }

        if (cantidad > calcularSaldo(codigoInsumo)) {
            return false;
        }

        MovimientoInsumo movimiento = new MovimientoInsumo(
                codigoInsumo,
                "SALIDA",
                cantidad,
                sector,
                LocalDate.now()
        );

        movimientos.add(movimiento);
        return true;
    }

    public int calcularSaldo(String codigoInsumo) {

        int saldo = 0;

        for (MovimientoInsumo movimiento : movimientos) {

            if (movimiento.getCodigoInsumo().equals(codigoInsumo)) {

                if (movimiento.getTipoMovimiento().equals("ENTRADA")) {
                    saldo += movimiento.getCantidad();
                } else {
                    saldo -= movimiento.getCantidad();
                }
            }
        }

        return saldo;
    }

    public List<MovimientoInsumo> getHistorialCompleto() {
        return Collections.unmodifiableList(
                new ArrayList<>(movimientos)
        );
    }

    public List<MovimientoInsumo> filtrarPorInsumo(String codigoInsumo) {

        List<MovimientoInsumo> resultado = new ArrayList<>();

        for (MovimientoInsumo movimiento : movimientos) {
            if (movimiento.getCodigoInsumo().equals(codigoInsumo)) {
                resultado.add(movimiento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public List<MovimientoInsumo> filtrarPorSector(String sector) {

        List<MovimientoInsumo> resultado = new ArrayList<>();

        for (MovimientoInsumo movimiento : movimientos) {
            if (movimiento.getSector().equalsIgnoreCase(sector)) {
                resultado.add(movimiento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }
}
