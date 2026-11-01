package ejercicio09;

public class Documento {

    private final String id;
    private final String nombre;
    private final String sector;
    private final int cantidadPaginas;

    public Documento(String id, String nombre, String sector,
            int cantidadPaginas) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El identificador no puede estar vacío."
            );
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío."
            );
        }

        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El sector no puede estar vacío."
            );
        }

        if (cantidadPaginas <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de páginas debe ser positiva."
            );
        }

        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.cantidadPaginas = cantidadPaginas;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSector() {
        return sector;
    }

    public int getCantidadPaginas() {
        return cantidadPaginas;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Documento: " + nombre
                + " | Sector: " + sector
                + " | Páginas: " + cantidadPaginas;
    }
}
