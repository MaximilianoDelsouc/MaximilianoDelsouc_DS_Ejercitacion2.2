package ejercicio03;

public class Libro {

    private final String codigo;
    private final String titulo;
    private final String autor;
    private final int cantidadEjemplares;

    public Libro(String codigo, String titulo,
            String autor, int cantidadEjemplares) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código inválido.");
        }

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título inválido.");
        }

        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor inválido.");
        }

        if (cantidadEjemplares < 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa."
            );
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    @Override
    public String toString() {
        return "Código: " + codigo
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Ejemplares: " + cantidadEjemplares;
    }
}
