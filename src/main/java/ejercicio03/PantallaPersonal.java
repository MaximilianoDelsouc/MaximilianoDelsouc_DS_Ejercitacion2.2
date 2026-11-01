package ejercicio03;

public class PantallaPersonal {

    private final CatalogoLibros catalogo = CatalogoLibros.getInstance();

    public void incorporarLibro(
            String codigo, String titulo,
            String autor, int cantidad) {

        Libro libro = new Libro(
                codigo, titulo, autor, cantidad
        );

        catalogo.agregarLibro(libro);

        System.out.println("Libro incorporado correctamente.");
    }

    public void actualizarEjemplares(
            String codigo, int cantidad) {

        boolean actualizado = catalogo.actualizarEjemplares(codigo, cantidad);

        if (actualizado) {
            System.out.println("Cantidad actualizada.");
        } else {
            System.out.println("No se encontró el libro.");
        }
    }
}
