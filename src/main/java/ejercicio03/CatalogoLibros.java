package ejercicio03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CatalogoLibros {
    
    private static final CatalogoLibros instancia = new CatalogoLibros();
    
    private final List<Libro> libros = new ArrayList<>();
    
    private CatalogoLibros() {
    }
    
    public static CatalogoLibros getInstance() {
        return instancia;
    }
    
    public void agregarLibro(Libro libro) {

        if (libro == null) {
            throw new IllegalArgumentException(
                    "El libro no puede ser nulo."
            );
        }

        for (Libro existente : libros) {
            if (existente.getCodigo().equalsIgnoreCase(
                    libro.getCodigo())) {

                throw new IllegalArgumentException(
                        "Ya existe un libro con ese código."
                );
            }
        }

        libros.add(libro);
    }
    
    public List<Libro> buscarPorTitulo(String titulo) {

        List<Libro> resultado = new ArrayList<>();

        if (titulo == null || titulo.trim().isEmpty()) {
            return Collections.unmodifiableList(resultado);
        }

        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase()
                    .contains(titulo.toLowerCase().trim())) {

                resultado.add(libro);
            }
        }

        return Collections.unmodifiableList(resultado);
    }
    
    public List<Libro> buscarPorAutor(String autor) {

        List<Libro> resultado = new ArrayList<>();

        if (autor == null || autor.trim().isEmpty()) {
            return Collections.unmodifiableList(resultado);
        }

        for (Libro libro : libros) {
            if (libro.getAutor().toLowerCase()
                    .contains(autor.toLowerCase().trim())) {

                resultado.add(libro);
            }
        }

        return Collections.unmodifiableList(resultado);
    }
    
    public boolean actualizarEjemplares(
            String codigo, int nuevaCantidad) {

        if (codigo == null || nuevaCantidad < 0) {
            throw new IllegalArgumentException(
                    "Código inválido o cantidad negativa."
            );
        }

        for (int i = 0; i < libros.size(); i++) {

            Libro libro = libros.get(i);

            if (libro.getCodigo().equalsIgnoreCase(codigo)) {

                Libro actualizado = new Libro(
                        libro.getCodigo(),
                        libro.getTitulo(),
                        libro.getAutor(),
                        nuevaCantidad
                );

                libros.set(i, actualizado);
                return true;
            }
        }

        return false;
    }
    
    public List<Libro> getLibros() {
        return Collections.unmodifiableList(
                new ArrayList<>(libros)
        );
    }
}
