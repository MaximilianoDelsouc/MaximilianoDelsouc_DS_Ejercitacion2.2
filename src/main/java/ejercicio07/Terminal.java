package ejercicio07;

public class Terminal {

    private final String identificador;
    private final GeneradorNumeros generador;

    public Terminal(String identificador) {
        this.identificador = identificador;
        generador = GeneradorNumeros.getInstance();
    }

    public void solicitarNumero() {
        int numero = generador.generarNumero(identificador);

        System.out.println(
                identificador + " recibió el número: " + numero
        );
    }

    public int consultarUltimoNumero() {
        return generador.getUltimoNumero();
    }
}
