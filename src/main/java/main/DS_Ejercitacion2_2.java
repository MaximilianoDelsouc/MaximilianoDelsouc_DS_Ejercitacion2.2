package main;

import ejercicio01.ConfiguracionBiblioteca;
import ejercicio02.Evento;
import ejercicio02.ModuloAtencionSocios;
import ejercicio02.ModuloDevoluciones;
import ejercicio02.ModuloPrestamos;
import ejercicio02.RegistroActividades;
import ejercicio03.CatalogoLibros;
import ejercicio03.PantallaConsulta;
import ejercicio03.PantallaPersonal;
import ejercicio04.AdministradorPrestamos;
import ejercicio04.Mostrador;
import ejercicio05.GestorReservas;
import ejercicio06.ConfiguracionHospital;
import ejercicio06.ModuloConsultorios;
import ejercicio06.ModuloRecepcion;
import ejercicio07.GeneradorNumeros;
import ejercicio07.RegistroAtencion;
import ejercicio07.Terminal;
import ejercicio08.MovimientoInsumo;
import ejercicio08.Sector;
import ejercicio09.GestorImpresion;
import java.time.LocalTime;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import ejercicio09.Documento;
import ejercicio10.AdministradorTurnos;
import ejercicio10.ComponenteHospital;
import ejercicio10.Turno;
import java.time.LocalDate;
import java.util.Arrays;

public class DS_Ejercitacion2_2 {

    public static void main(String[] args) {

        /**
         * EJERCICIO 1
         */
        separadorEjercicios(1);
        // Módulo de préstamos
        ConfiguracionBiblioteca config1 = ConfiguracionBiblioteca.getInstance();
        
        System.out.println("Módulo de préstamos");
        System.out.println(config1.getNombreBiblioteca());
        System.out.println(config1.getMaximoLibrosPorSocio());
        System.out.println(config1.getPlazoDevolucion());

        config1.setMaximoLibrosPorSocio(8);

        // Módulo de consultas
        ConfiguracionBiblioteca config2 = ConfiguracionBiblioteca.getInstance();

        System.out.println("Módulo de consultas");
        System.out.println(config2.getNombreBiblioteca());
        System.out.println(config2.getMaximoLibrosPorSocio());
        System.out.println(config2.getPlazoDevolucion());

        // Acceso desde los módulos
        ConfiguracionBiblioteca prestamos = ConfiguracionBiblioteca.getInstance();
        ConfiguracionBiblioteca consultas = ConfiguracionBiblioteca.getInstance();

        // Comprobar la identidad
        System.out.println("\n");
        System.out.println(prestamos == consultas);
        prestamos.setMaximoLibrosPorSocio(10);
        System.out.println(consultas.getMaximoLibrosPorSocio());

        /**
         * EJERCICIO 2
         */
        separadorEjercicios(2);
        // Creamos los módulos
        ModuloPrestamos prestamos2 = new ModuloPrestamos();
        ModuloDevoluciones devoluciones2 = new ModuloDevoluciones();
        ModuloAtencionSocios atencion = new ModuloAtencionSocios();

        // Cada módulo registra una actividad
        prestamos2.realizarPrestamo();
        atencion.registrarSocio();
        devoluciones2.realizarDevolucion();

        // Obtenemos la instancia del registro
        RegistroActividades registro = RegistroActividades.getInstance();

        // Consultamos el historial completo
        System.out.println("HISTORIAL COMPLETO");

        for (Evento evento : registro.getHistorial()) {
            System.out.println(evento);
        }

        // Filtramos por sector
        System.out.println("\nACTIVIDADES DE PRÉSTAMOS");

        for (Evento evento
                : registro.filtrarPorSector("Préstamos")) {
            System.out.println(evento);
        }

        // Consultamos la cantidad de eventos
        System.out.println(
                "\nCantidad de eventos: "
                + registro.getCantidadEventos()
        );

        // Comprobamos que los módulos utilizan
        // la misma instancia
        RegistroActividades instancia1
                = RegistroActividades.getInstance();

        RegistroActividades instancia2
                = RegistroActividades.getInstance();

        RegistroActividades instancia3
                = RegistroActividades.getInstance();

        System.out.println(
                "\n¿Los tres sectores utilizan el mismo objeto? "
                + (instancia1 == instancia2
                && instancia2 == instancia3)
        );

        /**
         * EJERCICIO 03
         */
        separadorEjercicios(3);
        // Creamos ambas pantallas
        PantallaPersonal personal = new PantallaPersonal();
        PantallaConsulta consulta = new PantallaConsulta();

        // El personal incorpora un libro
        personal.incorporarLibro(
                "L001",
                "Clean Code",
                "Robert C. Martin",
                5
        );

        // La pantalla de consulta busca el libro        
        System.out.println("BÚSQUEDA POR TÍTULO");

        consulta.buscarPorTitulo("Clean Code");

        // El personal actualiza los ejemplares
        personal.actualizarEjemplares("L001", 10);

        // La pantalla de consulta ve la cantidad actualizada
        System.out.println("\nBÚSQUEDA POR AUTOR");

        consulta.buscarPorAutor("Robert C. Martin");

        // Comprobación de identidad
        CatalogoLibros catalogo1 = CatalogoLibros.getInstance();

        CatalogoLibros catalogo2 = CatalogoLibros.getInstance();

        System.out.println(
                "\n¿Ambas pantallas utilizan el mismo catálogo? "
                + (catalogo1 == catalogo2)
        );

        /**
         * EJERCICIO 04
         */
        separadorEjercicios(4);
        Mostrador mostrador1 = new Mostrador();
        Mostrador mostrador2 = new Mostrador();

        // Comprobamos que ambos mostradores utilizan el mismo administrador.        
        System.out.println("¿Comparten el administrador? " + (AdministradorPrestamos.getInstance() == AdministradorPrestamos.getInstance()));

        System.out.println("--- PRIMER MOSTRADOR ---");

        boolean prestamo1 = mostrador1.prestarEjemplar("LIBRO-001", "SOCIO-01");

        if (prestamo1) {
            System.out.println("Préstamo registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar el préstamo.");
        }

        System.out.println("\n--- SEGUNDO MOSTRADOR ---");

        // Intenta prestar el mismo ejemplar a otro socio.
        boolean prestamo2 = mostrador2.prestarEjemplar("LIBRO-001", "SOCIO-02");

        if (prestamo2) {
            System.out.println("Préstamo registrado correctamente.");
        } else {
            System.out.println("No se pudo prestar el ejemplar: ya está prestado.");
        }

        System.out.println("\n--- CONSULTA DE PRÉSTAMOS ---");

        System.out.println("Préstamos del SOCIO-01:");
        System.out.println(mostrador2.consultarPrestamosSocio("SOCIO-01"));

        System.out.println("\nPréstamos del SOCIO-02:");
        System.out.println(mostrador1.consultarPrestamosSocio("SOCIO-02"));

        System.out.println("\n--- DEVOLUCIÓN ---");

        boolean devolucion = mostrador2.devolverEjemplar("LIBRO-001");

        if (devolucion) {
            System.out.println("Devolución registrada correctamente.");
        } else {
            System.out.println("No se pudo realizar la devolución.");
        }

        System.out.println("\n--- NUEVO PRÉSTAMO ---");

        // Después de la devolución, el segundo mostrador puede prestarlo.
        boolean prestamo3 = mostrador2.prestarEjemplar("LIBRO-001", "SOCIO-02");

        if (prestamo3) {
            System.out.println("Préstamo registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar el préstamo.");
        }

        System.out.println("\nCantidad de préstamos activos: " + AdministradorPrestamos.getInstance().getCantidadPrestamosActivos());

        /**
         * EJERCICIO 05
         */
        separadorEjercicios(5);
        final int CANTIDAD_SOCIOS = 30;

        GestorReservas gestor
                = GestorReservas.getInstance();

        // Contador de reservas aceptadas
        AtomicInteger aceptadas = new AtomicInteger(0);

        // Coordinación de los hilos
        CountDownLatch preparados = new CountDownLatch(CANTIDAD_SOCIOS);

        CountDownLatch inicio = new CountDownLatch(1);

        // Creamos un grupo de 30 hilos
        ExecutorService ejecutor = Executors.newFixedThreadPool(CANTIDAD_SOCIOS);

        // Generamos las solicitudes
        for (int i = 1; i <= CANTIDAD_SOCIOS; i++) {

            final String idSocio = "SOCIO-" + i;

            ejecutor.execute(() -> {

                // Avisamos que este hilo está preparado
                preparados.countDown();

                try {
                    // Esperamos la señal de inicio
                    inicio.await();

                    boolean resultado = gestor.reservar(idSocio);

                    if (resultado) {
                        aceptadas.incrementAndGet();

                        System.out.println(
                                idSocio + ": reserva aceptada."
                        );
                    } else {
                        System.out.println(
                                idSocio + ": reserva rechazada."
                        );
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Esperamos a que los 30 hilos estén preparados
        try {
            preparados.await();
            
            System.out.println("Iniciando solicitudes...\n");

            // Liberamos todos los hilos
            inicio.countDown();

            // Cerramos el ejecutor y esperamos su finalización
            ejecutor.shutdown();

            ejecutor.awaitTermination(1, TimeUnit.MINUTES);

            // Consultamos los resultados
            System.out.println(
                    "\nRESULTADOS");

            System.out.println(
                    "Reservas aceptadas: " + aceptadas.get()
            );

            System.out.println(
                    "Reservas activas: " + gestor.getCantidadReservas()
            );

            System.out.println(
                    "Lugares disponibles: "
                    + gestor.getLugaresDisponibles()
            );

            // Mostramos las reservas activas
            System.out.println(
                    "\nRESERVAS ACTIVAS");

            Set<String> reservas = gestor.getReservasActivas();

            for (String socio : reservas) {
                System.out.println(socio);
            }

            // Intentamos cancelar una reserva inexistente
            System.out.println(
                    "\nPRUEBA DE CANCELACIÓN");

            boolean cancelada
                    = gestor.cancelarReserva("SOCIO-999");

            System.out.println(
                    "¿Se canceló la reserva inexistente? " + cancelada
            );

            System.out.println(
                    "Lugares disponibles: "
                    + gestor.getLugaresDisponibles()
            );

            // Cancelamos una reserva existente
            String socioExistente = reservas.iterator().next();

            boolean cancelacionExitosa
                    = gestor.cancelarReserva(socioExistente);

            System.out.println(
                    "\n¿Se canceló " + socioExistente + "? "
                    + cancelacionExitosa
            );

            System.out.println(
                    "Lugares disponibles: "
                    + gestor.getLugaresDisponibles()
            );

            // Comprobamos la identidad del Singleton
            GestorReservas gestor2 = GestorReservas.getInstance();

            System.out.println(
                    "\n¿Es la misma instancia? "
                    + (gestor == gestor2)
            );
        } catch (InterruptedException e) {
            System.out.println("Algo ha salido mal.");
        }

        /**
         * EJERCICIO 06
         */
        separadorEjercicios(6);
        // Todavía no se solicitó la instancia.        
        System.out.println("Instancias creadas: " + ConfiguracionHospital.getCantidadInstancias());

        // Se crean los módulos.
        ModuloRecepcion recepcion = new ModuloRecepcion();
        ModuloConsultorios consultorios = new ModuloConsultorios();

        System.out.println("--- VERIFICACIÓN DEL SINGLETON ---");

        System.out.println("Instancias creadas: " + ConfiguracionHospital.getCantidadInstancias());

        System.out.println("¿Ambos módulos comparten la instancia? "
                + (ConfiguracionHospital.getInstance()
                == ConfiguracionHospital.getInstance()));

        System.out.println("\n--- CONFIGURACIÓN INICIAL ---");

        recepcion.mostrarConfiguracion();

        System.out.println("\n--- MODIFICACIONES DESDE RECEPCIÓN ---");

        recepcion.cambiarNombreHospital("Hospital Central");
        recepcion.cambiarHorario(
                LocalTime.of(7, 0),
                LocalTime.of(19, 0)
        );

        System.out.println("\n--- CONSULTA DESDE CONSULTORIOS ---");

        consultorios.mostrarConfiguracion();

        System.out.println("\n--- MODIFICACIÓN DESDE CONSULTORIOS ---");

        consultorios.cambiarDuracionTurnos(20);

        System.out.println("\n--- CONSULTA DESDE RECEPCIÓN ---");

        recepcion.mostrarConfiguracion();

        System.out.println("\nInstancias creadas al finalizar: " + ConfiguracionHospital.getCantidadInstancias());

        /**
         * EJERCICIO 07
         */
        separadorEjercicios(7);
        
        Terminal terminal1 = new Terminal("Terminal 1");
        Terminal terminal2 = new Terminal("Terminal 2");
        Terminal terminal3 = new Terminal("Terminal 3");
        
        System.out.println("--- SOLICITUDES DE NÚMEROS ---");

        for (int i = 1; i <= 20; i++) {

            // Alternamos las solicitudes entre las tres terminales.
            switch (i % 3) {
                case 1:
                    terminal1.solicitarNumero();
                    break;

                case 2:
                    terminal2.solicitarNumero();
                    break;

                case 0:
                    terminal3.solicitarNumero();
                    break;
            }
        }

        System.out.println("\n--- CONSULTA DEL ÚLTIMO NÚMERO ---");

        System.out.println("Último número emitido: "
                + terminal1.consultarUltimoNumero());

        System.out.println("\n--- HISTORIAL DE ATENCIÓN ---");

        GeneradorNumeros generador = GeneradorNumeros.getInstance();

        for (RegistroAtencion registroAtencion : generador.getHistorial()) {
            System.out.println(registroAtencion);
        }

        System.out.println("\n--- VERIFICACIÓN DEL SINGLETON ---");

        System.out.println("¿Las terminales comparten el generador? "
                + (GeneradorNumeros.getInstance()
                == GeneradorNumeros.getInstance()));

        /**
         * EJERCICIO 08
         */
        separadorEjercicios(8);
        
        Sector deposito = new Sector("Depósito");
        Sector consultorios2 = new Sector("Consultorios");
        Sector laboratorio = new Sector("Laboratorio");
        
        System.out.println("--- REGISTRO DE ENTRADAS ---");

        // El stock inicial también se registra como una entrada.
        deposito.registrarEntrada("INS-001", 100);
        deposito.registrarEntrada("INS-002", 50);

        System.out.println("Stock inicial de INS-001: " + consultorios2.consultarSaldo("INS-001"));

        System.out.println("\n--- REGISTRO DE SALIDAS ---");

        boolean salida1 = consultorios2.registrarSalida("INS-001", 30);

        if (salida1) {
            System.out.println("Consultorios retiró 30 unidades.");
        }

        boolean salida2 = laboratorio.registrarSalida("INS-001", 20);

        if (salida2) {
            System.out.println("Laboratorio retiró 20 unidades.");
        }

        System.out.println("\n--- NUEVA ENTRADA ---");

        deposito.registrarEntrada("INS-001", 40);

        System.out.println("Depósito ingresó 40 unidades.");

        System.out.println("\n--- INTENTO DE SALIDA INVÁLIDA ---");

        boolean salida3 = laboratorio.registrarSalida("INS-001", 200);

        if (salida3) {
            System.out.println("Salida registrada.");
        } else {
            System.out.println("Salida rechazada: saldo insuficiente.");
        }

        System.out.println("\n--- CONSULTA DE SALDOS ---");

        System.out.println("Saldo INS-001: "
                + deposito.consultarSaldo("INS-001"));

        System.out.println("Saldo INS-002: "
                + laboratorio.consultarSaldo("INS-002"));

        System.out.println("\n--- HISTORIAL COMPLETO ---");

        for (MovimientoInsumo movimiento
                : deposito.consultarHistorial()) {
            System.out.println(movimiento);
        }

        System.out.println("\n--- MOVIMIENTOS DE INS-001 ---");

        for (MovimientoInsumo movimiento
                : laboratorio.consultarMovimientosPorInsumo("INS-001")) {
            System.out.println(movimiento);
        }

        System.out.println("\n--- MOVIMIENTOS DE CONSULTORIOS ---");

        for (MovimientoInsumo movimiento
                : deposito.consultarMovimientosPorSector("Consultorios")) {
            System.out.println(movimiento);
        }

        System.out.println("\n--- VERIFICACIÓN DEL SINGLETON ---");

        System.out.println("¿Los tres sectores comparten el registro? "
                + (deposito.consultarHistorial()
                == consultorios2.consultarHistorial()));
        /**
         * EJERCICIO 09
         */
        separadorEjercicios(9);

        final int CANTIDAD_HILOS = 10;
        final int DOCUMENTOS_POR_HILO = 3;

        GestorImpresion gestorImpresion = GestorImpresion.getInstance();

        ExecutorService ejecutorService = Executors.newFixedThreadPool(CANTIDAD_HILOS);

        CountDownLatch preparados2 = new CountDownLatch(CANTIDAD_HILOS);

        CountDownLatch inicio2 = new CountDownLatch(1);

        // Almacenará las referencias obtenidas por los diez hilos.
        Set<GestorImpresion> instancias = ConcurrentHashMap.newKeySet();

        String[] sectores = {
            "Recepción",
            "Facturación",
            "Archivo"
        };
        
        System.out.println("--- ENVÍO DE DOCUMENTOS ---");

        for (int i = 1; i <= CANTIDAD_HILOS; i++) {

            final int numeroTerminal = i;

            ejecutorService.execute(() -> {

                // Cada hilo obtiene la instancia del Singleton.
                GestorImpresion generador2 = GestorImpresion.getInstance();

                instancias.add(generador2);

                preparados2.countDown();

                try {
                    // Espera hasta que todos los hilos estén preparados.
                    inicio2.await();

                    String sector
                            = sectores[(numeroTerminal - 1) % sectores.length];

                    for (int j = 1; j <= DOCUMENTOS_POR_HILO; j++) {

                        String id = "DOC-T" + numeroTerminal + "-" + j;

                        Documento documento = new Documento(
                                id,
                                "Documento " + id,
                                sector,
                                j + 1
                        );

                        boolean agregado
                                = generador2.encolarDocumento(documento);

                        if (agregado) {
                            System.out.println(
                                    "Terminal " + numeroTerminal
                                    + " incorporó " + id
                            );
                        } else {
                            System.out.println(
                                    "Documento duplicado: " + id
                            );
                        }
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        try {

            // Esperamos a que los diez hilos estén listos.
            preparados2.await();

            // Habilitamos el inicio de las solicitudes.
            inicio2.countDown();

            ejecutorService.shutdown();

            if (!ejecutorService.awaitTermination(1, TimeUnit.MINUTES)) {
                ejecutorService.shutdownNow();
                System.out.println("No finalizaron todas las solicitudes.");
                return;
            }

        } catch (InterruptedException e) {
            ejecutorService.shutdownNow();
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("\n--- VERIFICACIÓN DEL SINGLETON ---");

        System.out.println(
                "Cantidad de instancias utilizadas por los hilos: "
                + instancias.size()
        );

        System.out.println(
                "¿Todos utilizaron el mismo gestor? "
                + (instancias.size() == 1)
        );

        System.out.println("\nDocumentos pendientes: "
                + gestorImpresion.getCantidadPendientes());

        System.out.println("\n--- PROCESAMIENTO DE DOCUMENTOS ---");

        gestorImpresion.procesarDocumentos();

        System.out.println("\n--- INFORME DE IMPRESIÓN ---");

        for (Documento documento : gestorImpresion.getInformeProcesados()) {
            System.out.println(documento);
        }

        System.out.println("\n--- RESUMEN FINAL ---");

        System.out.println("Documentos procesados: "
                + gestorImpresion.getCantidadProcesados());

        System.out.println("Documentos pendientes: "
                + gestorImpresion.getCantidadPendientes());

        /**
         * EJERCICIO 10
         */
        separadorEjercicios(10);
        
        final int CANTIDAD_HILOS_2 = 20;

        final String PROFESIONAL = "Dr. Martinez";
        final LocalDate FECHA = LocalDate.now().plusDays(1);
        final LocalTime HORARIO = LocalTime.of(10, 0);

        // Creamos los dos componentes.
        ComponenteHospital recepcionHospital = new ComponenteHospital("Recepción");

        ComponenteHospital autoservicio = new ComponenteHospital("Autoservicio");

        AdministradorTurnos administrador = AdministradorTurnos.getInstance();

        // Cargamos los horarios disponibles.
        administrador.cargarHorarios(
                PROFESIONAL,
                FECHA,
                Arrays.asList(
                        LocalTime.of(10, 0),
                        LocalTime.of(10, 30),
                        LocalTime.of(11, 0)
                )
        );
        
        System.out.println("--- AGENDA INICIAL ---");

        recepcionHospital.mostrarAgenda(PROFESIONAL, FECHA);

        // Preparación de la simulación concurrente.
        ExecutorService ejecutor2 = Executors.newFixedThreadPool(CANTIDAD_HILOS_2);

        CountDownLatch preparados3 = new CountDownLatch(CANTIDAD_HILOS_2);

        CountDownLatch inicio3 = new CountDownLatch(1);

        AtomicInteger reservasExitosas = new AtomicInteger(0);

        // Permite comprobar que todos los hilos obtuvieron
        // la misma instancia del administrador.
        Set<AdministradorTurnos> instanciasTurnos = ConcurrentHashMap.newKeySet();

        System.out.println("\n--- SOLICITUDES CONCURRENTES ---");

        for (int i = 1; i <= CANTIDAD_HILOS_2; i++) {

            final int numeroPaciente = i;

            ejecutor2.execute(() -> {

                AdministradorTurnos gestorTurnos = AdministradorTurnos.getInstance();

                instanciasTurnos.add(gestorTurnos);

                preparados3.countDown();

                try {
                    // Todos esperan hasta que estén preparados.
                    inicio3.await();

                    String idPaciente = "PACIENTE-" + numeroPaciente;

                    // Alternamos entre recepción y autoservicio.
                    ComponenteHospital componente;

                    if (numeroPaciente % 2 == 0) {
                        componente = recepcionHospital;
                    } else {
                        componente = autoservicio;
                    }

                    boolean reservado = componente.solicitarTurno(
                            idPaciente,
                            PROFESIONAL,
                            FECHA,
                            HORARIO
                    );

                    if (reservado) {
                        reservasExitosas.incrementAndGet();

                        System.out.println(
                                idPaciente + " obtuvo el turno."
                        );

                    } else {
                        System.out.println(
                                idPaciente + " no pudo obtener el turno."
                        );
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        try {

            // Esperamos a que todos los hilos estén preparados.
            preparados3.await();

            // Liberamos los veinte hilos.
            inicio3.countDown();

            ejecutor2.shutdown();

            if (!ejecutor2.awaitTermination(1, TimeUnit.MINUTES)) {
                ejecutor2.shutdownNow();
                System.out.println("La simulación no finalizó correctamente.");
                return;
            }

        } catch (InterruptedException e) {
            ejecutor2.shutdownNow();
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("\n--- RESULTADOS ---");

        System.out.println("Reservas exitosas: "
                + reservasExitosas.get());

        System.out.println("Instancias utilizadas: "
                + instanciasTurnos.size());

        System.out.println("¿Todos utilizaron el mismo administrador? "
                + (instanciasTurnos.size() == 1));

        System.out.println("\n--- AGENDA DESDE RECEPCIÓN ---");

        recepcionHospital.mostrarAgenda(PROFESIONAL, FECHA);

        System.out.println("\n--- AGENDA DESDE AUTOSERVICIO ---");

        autoservicio.mostrarAgenda(PROFESIONAL, FECHA);

        // Intentamos cancelar un horario que no tiene una reserva
        // y que tampoco fue cargado en la agenda.
        System.out.println("\n--- CANCELACIÓN INEXISTENTE ---");

        boolean cancelacionInexistente
                = recepcionHospital.cancelarTurno(
                        PROFESIONAL,
                        FECHA,
                        LocalTime.of(11, 30)
                );

        System.out.println(
                "¿Se realizó la cancelación? " + cancelacionInexistente
        );

        // Comprobamos que la reserva original sigue existiendo.
        recepcionHospital.mostrarAgenda(PROFESIONAL, FECHA);

        // Obtenemos el turno que ganó la competencia.
        Turno turnoReservado = administrador
                .consultarAgenda(PROFESIONAL, FECHA)
                .get(HORARIO);

        System.out.println("\n--- CANCELACIÓN DE TURNO EXISTENTE ---");

        if (turnoReservado != null) {

            System.out.println("Turno a cancelar: "
                    + turnoReservado);

            boolean cancelado = autoservicio.cancelarTurno(
                    PROFESIONAL,
                    FECHA,
                    HORARIO
            );

            System.out.println("¿Se canceló correctamente? " + cancelado);
        }

        System.out.println("\n--- AGENDA FINAL ---");

        recepcionHospital.mostrarAgenda(PROFESIONAL, FECHA);
    }

    private static void separadorEjercicios(int numero) {
        System.out.println("\n\n>>>> Ejercicio " + numero + " <<<<\n");
    }
}
