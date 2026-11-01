package ejercicio01;

public class ConfiguracionBiblioteca {
   
    private static ConfiguracionBiblioteca instancia;

    private String nombreBiblioteca;
    private int maximoLibrosPorSocio;
    private int plazoDevolucion;

    private ConfiguracionBiblioteca() {
        this.nombreBiblioteca = "Biblioteca Central";
        this.maximoLibrosPorSocio = 5;
        this.plazoDevolucion = 15;
    }
    
    public static ConfiguracionBiblioteca getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracionBiblioteca();
        }
        return instancia;
    }
   
    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public int getMaximoLibrosPorSocio() {
        return maximoLibrosPorSocio;
    }

    public int getPlazoDevolucion() {
        return plazoDevolucion;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        if (nombreBiblioteca == null || nombreBiblioteca.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre de la biblioteca no puede estar vacío."
            );
        }
        this.nombreBiblioteca = nombreBiblioteca;
    }

    public void setMaximoLibrosPorSocio(int maximoLibrosPorSocio) {
        if (maximoLibrosPorSocio <= 0) {
            throw new IllegalArgumentException(
                    "El máximo de libros debe ser mayor que cero."
            );
        }
        this.maximoLibrosPorSocio = maximoLibrosPorSocio;
    }

    public void setPlazoDevolucion(int plazoDevolucion) {
        if (plazoDevolucion <= 0) {
            throw new IllegalArgumentException(
                    "El plazo de devolución debe ser mayor que cero."
            );
        }
        this.plazoDevolucion = plazoDevolucion;
    }
}