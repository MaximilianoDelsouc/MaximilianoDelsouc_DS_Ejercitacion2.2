package ejercicio09;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

public class GestorImpresion {

    private static class SingletonHolder {

        private static final GestorImpresion INSTANCIA
                = new GestorImpresion();
    }

    private final BlockingQueue<Documento> cola;
    private final Set<String> identificadores;
    private final List<Documento> procesados;

    private GestorImpresion() {
        cola = new LinkedBlockingQueue<>();
        identificadores = ConcurrentHashMap.newKeySet();
        procesados = new ArrayList<>();
    }

    public static GestorImpresion getInstance() {
        return SingletonHolder.INSTANCIA;
    }

    public boolean encolarDocumento(Documento documento) {

        if (documento == null) {
            throw new IllegalArgumentException(
                    "El documento no puede ser nulo."
            );
        }

        // add() devuelve false si el identificador ya existe.
        if (!identificadores.add(documento.getId())) {
            return false;
        }

        cola.offer(documento);
        return true;
    }

    public synchronized void procesarDocumentos() {

        Documento documento;

        while ((documento = cola.poll()) != null) {

            System.out.println(
                    "Imprimiendo: " + documento.getNombre()
                    + " | ID: " + documento.getId()
            );

            System.out.println(
                    "Sector: " + documento.getSector()
                    + " | Páginas: " + documento.getCantidadPaginas()
            );

            System.out.println("Impresión finalizada.\n");

            procesados.add(documento);
        }
    }

    public synchronized List<Documento> getInformeProcesados() {
        return Collections.unmodifiableList(new ArrayList<>(procesados));
    }

    public int getCantidadPendientes() {
        return cola.size();
    }

    public synchronized int getCantidadProcesados() {
        return procesados.size();
    }
}
