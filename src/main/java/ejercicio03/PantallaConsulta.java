package ejercicio03;

public class PantallaConsulta {

    private final CatalogoLibros catalogo
            = CatalogoLibros.getInstance();

    public void buscarPorTitulo(String titulo) {

        for (Libro libro : catalogo.buscarPorTitulo(titulo)) {
            System.out.println(libro);
        }
    }

    public void buscarPorAutor(String autor) {

        for (Libro libro : catalogo.buscarPorAutor(autor)) {
            System.out.println(libro);
        }
    }
}
