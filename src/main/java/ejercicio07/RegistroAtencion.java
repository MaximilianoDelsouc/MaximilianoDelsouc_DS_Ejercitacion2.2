package ejercicio07;

public class RegistroAtencion {

    private final int numero;
    private final String terminal;

    public RegistroAtencion(int numero, String terminal) {
        this.numero = numero;
        this.terminal = terminal;
    }

    public int getNumero() {
        return numero;
    }

    public String getTerminal() {
        return terminal;
    }

    @Override
    public String toString() {
        return "Número: " + numero
                + " | Terminal: " + terminal;
    }
}
