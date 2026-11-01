package ejercicio08;

import java.time.LocalDate;

public class MovimientoInsumo {

    private final String codigoInsumo;
    private final String tipoMovimiento;
    private final int cantidad;
    private final String sector;
    private final LocalDate fecha;

    public MovimientoInsumo(String codigoInsumo, String tipoMovimiento,
            int cantidad, String sector, LocalDate fecha) {

        if (codigoInsumo == null || codigoInsumo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El código del insumo no puede estar vacío."
            );
        }

        if (!"ENTRADA".equals(tipoMovimiento)
                && !"SALIDA".equals(tipoMovimiento)) {
            throw new IllegalArgumentException(
                    "El tipo debe ser ENTRADA o SALIDA."
            );
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser positiva."
            );
        }

        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El sector no puede estar vacío."
            );
        }

        if (fecha == null) {
            throw new IllegalArgumentException(
                    "La fecha no puede ser nula."
            );
        }

        this.codigoInsumo = codigoInsumo;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = fecha;
    }

    public String getCodigoInsumo() {
        return codigoInsumo;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getSector() {
        return sector;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Insumo: " + codigoInsumo
                + " | Tipo: " + tipoMovimiento
                + " | Cantidad: " + cantidad
                + " | Sector: " + sector
                + " | Fecha: " + fecha;
    }
}
