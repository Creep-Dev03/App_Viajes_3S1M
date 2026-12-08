package ui;

/**
 * Interfaz de usuario en consola con las 10 opciones principales del sistema.
 * Delega toda la logica de negocio y calculo de rutas a la capa de servicios.
 */

import graph.DijkstraEngine;
import graph.GrafoCiudad;
import graph.ResultadoRuta;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.Conductor;
import model.Ubicacion;
import model.Usuario;
import model.Viaje;
import service.AuditoriaService;
import service.ConductorService;
import service.UsuarioService;
import service.ViajeService;
import util.InputValidator;


public class MenuConsola {
    private GrafoCiudad grafo;
    private DijkstraEngine dijkstra;
    private UsuarioService usuarioService;
    private ConductorService conductorService;
    private ViajeService viajeService;
    private AuditoriaService auditoriaService;
    private InputValidator input;

    public MenuConsola(GrafoCiudad grafo, DijkstraEngine dijkstra,
                       UsuarioService usuarioService, ConductorService conductorService,
                       ViajeService viajeService, AuditoriaService auditoriaService) {
        this.grafo = grafo;
        this.dijkstra = dijkstra;
        this.usuarioService = usuarioService;
        this.conductorService = conductorService;
        this.viajeService = viajeService;
        this.auditoriaService = auditoriaService;
        this.input = new InputValidator(new Scanner(System.in));
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n==============================");
            System.out.println("  SISTEMA DE GESTION DE VIAJES");
            System.out.println("==============================");
            System.out.println("1. Administracion de usuarios");
            System.out.println("2. Administracion de conductores");
            System.out.println("3. Administracion del mapa");
            System.out.println("4. Solicitar un viaje");
            System.out.println("5. Consultar viajes");
            System.out.println("6. Consultar historial de usuario");
            System.out.println("7. Consultar conductores disponibles");
            System.out.println("8. Consultar ultimas operaciones");
            System.out.println("9. Reportes y estadisticas");
            System.out.println("0. Salir");
            opcion = input.leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> menuUsuarios();
                    case 2 -> menuConductores();
                    case 3 -> menuMapa();
                    case 4 -> opcionSolicitarViaje();
                    case 5 -> menuViajes();
                    case 6 -> opcionHistorialUsuario();
                    case 7 -> opcionConductoresDisponibles();
                    case 8 -> opcionUltimasOperaciones();
                    case 9 -> opcionReportes();
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void menuUsuarios() {
        System.out.println("\n--- ADMINISTRACION DE USUARIOS ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Buscar usuario por ID");
        System.out.println("3. Modificar datos de usuario");
        System.out.println("4. Listar todos los usuarios");
        int op = input.leerEntero("Opcion: ");

        switch (op) {
            case 1 -> {
                int id = input.leerEntero("ID: ");
                String nombre = input.leerTexto("Nombre completo: ");
                String tel = input.leerTexto("Telefono: ");
                String correo = input.leerTexto("Correo: ");
                usuarioService.registrarUsuario(new Usuario(id, nombre, tel, correo));
                auditoriaService.registrarOperacion("Usuario registrado: ID " + id);
                System.out.println("Usuario registrado correctamente.");
            }
            case 2 -> {
                int id = input.leerEntero("ID del usuario: ");
                Usuario u = usuarioService.buscarPorId(id);
                if (u == null) {
                    System.out.println("Usuario no encontrado.");
                } else {
                    System.out.println(u);
                    System.out.println("Viajes completados: " + viajeService.contarViajesUsuario(id));
                }
            }
            case 3 -> {
                int id = input.leerEntero("ID del usuario a modificar: ");
                Usuario u = usuarioService.buscarPorId(id);
                if (u == null) {
                    System.out.println("Usuario no encontrado.");
                } else {
                    u.setNombre(input.leerTexto("Nuevo nombre: "));
                    u.setTelefono(input.leerTexto("Nuevo telefono: "));
                    u.setCorreo(input.leerTexto("Nuevo correo: "));
                    auditoriaService.registrarOperacion("Usuario modificado: ID " + id);
                    System.out.println("Datos actualizados.");
                }
            }
            case 4 -> {
                List<Usuario> lista = usuarioService.listarUsuarios();
                if (lista.isEmpty()) System.out.println("No hay usuarios registrados.");
                else lista.forEach(System.out::println);
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    private void menuConductores() {
        System.out.println("\n--- ADMINISTRACION DE CONDUCTORES ---");
        System.out.println("1. Registrar conductor");
        System.out.println("2. Buscar conductor por ID");
        System.out.println("3. Conectar conductor (entrar a cola)");
        System.out.println("4. Desconectar conductor");
        System.out.println("5. Consultar historial de un conductor");
        System.out.println("6. Listar todos los conductores");
        int op = input.leerEntero("Opcion: ");

        switch (op) {
            case 1 -> {
                int id = input.leerEntero("ID: ");
                String nombre = input.leerTexto("Nombre completo: ");
                String tel = input.leerTexto("Telefono: ");
                String vehiculo = input.leerTexto("Vehiculo: ");
                String placas = input.leerTexto("Placas: ");
                conductorService.registrarConductor(new Conductor(id, nombre, tel, vehiculo, placas));
                auditoriaService.registrarOperacion("Conductor registrado: ID " + id);
                System.out.println("Conductor registrado correctamente.");
            }
            case 2 -> {
                int id = input.leerEntero("ID del conductor: ");
                Conductor c = conductorService.buscarPorId(id);
                System.out.println(c != null ? c : "Conductor no encontrado.");
            }
            case 3 -> {
                int id = input.leerEntero("ID del conductor a conectar: ");
                conductorService.conectarConductor(id);
                auditoriaService.registrarOperacion("Conductor conectado a cola: ID " + id);
                System.out.println("Conductor disponible en la cola FIFO.");
            }
            case 4 -> {
                int id = input.leerEntero("ID del conductor a desconectar: ");
                conductorService.desconectarConductor(id);
                auditoriaService.registrarOperacion("Conductor desconectado: ID " + id);
                System.out.println("Conductor desconectado.");
            }
            case 5 -> {
                int id = input.leerEntero("ID del conductor: ");
                List<Viaje> historial = viajeService.obtenerHistorialConductor(id);
                if (historial.isEmpty()) System.out.println("El conductor no tiene viajes registrados.");
                else historial.forEach(System.out::println);
            }
            case 6 -> {
                List<Conductor> todos = conductorService.listarTodos();
                if (todos.isEmpty()) System.out.println("No hay conductores.");
                else todos.forEach(System.out::println);
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    private void menuMapa() {
        System.out.println("\n--- ADMINISTRACION DEL MAPA ---");
        System.out.println("1. Mostrar mapa en modo texto");
        System.out.println("2. Mostrar todas las ubicaciones");
        System.out.println("3. Registrar nueva ubicacion");
        System.out.println("4. Registrar conexion entre ubicaciones");
        System.out.println("5. Consultar conexiones de una ubicacion");
        System.out.println("6. Calcular ruta mas corta (Dijkstra)");
        int op = input.leerEntero("Opcion: ");

        switch (op) {
            case 1 -> System.out.println(grafo.mostrarMapaTexto());
            case 2 -> grafo.obtenerTodasUbicaciones().forEach(System.out::println);
            case 3 -> {
                String id = input.leerTexto("ID de ubicacion (ej. H): ").toUpperCase();
                String nombre = input.leerTexto("Nombre del lugar: ");
                grafo.agregarUbicacion(new Ubicacion(id, nombre));
                auditoriaService.registrarOperacion("Ubicacion agregada: " + id + " - " + nombre);
                System.out.println("Ubicacion agregada.");
            }
            case 4 -> {
                String origen = input.leerTexto("ID origen: ").toUpperCase();
                String destino = input.leerTexto("ID destino: ").toUpperCase();
                double dist = input.leerDecimal("Distancia (km): ");
                grafo.agregarConexion(origen, destino, dist);
                auditoriaService.registrarOperacion("Conexion agregada: " + origen + " <-> " + destino + " (" + dist + " km)");
                System.out.println("Conexion registrada en ambos sentidos.");
            }
            case 5 -> {
                String id = input.leerTexto("ID de ubicacion: ").toUpperCase();
                if (!grafo.existeUbicacion(id)) {
                    System.out.println("No existe esa ubicacion.");
                } else {
                    Map<String, Double> vecinos = grafo.obtenerVecinos(id);
                    System.out.println("Conexiones desde " + id + ": " + vecinos);
                }
            }
            case 6 -> {
                String origen = input.leerTexto("Origen ID: ").toUpperCase();
                String destino = input.leerTexto("Destino ID: ").toUpperCase();
                ResultadoRuta res = dijkstra.calcularRutaMasCorta(grafo, origen, destino);
                if (!res.isExisteRuta()) {
                    System.out.println("No hay ruta disponible entre " + origen + " y " + destino + ".");
                } else {
                    System.out.println("Ruta optima: " + formatearRuta(res.getRuta()));
                    System.out.println("Distancia total: " + res.getDistanciaTotal() + " km");
                }
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    private void opcionSolicitarViaje() {
        System.out.println("\n==== SOLICITAR VIAJE ====");
        int usuarioId = input.leerEntero("Ingrese ID del usuario: ");
        System.out.println("Ubicaciones disponibles:");
        for (Ubicacion u : grafo.obtenerTodasUbicaciones()) {
            System.out.println("  " + u.getId() + ". " + u.getNombre());
        }
        String origen = input.leerTexto("Origen: ");
        String destino = input.leerTexto("Destino: ");

        Viaje viaje = viajeService.solicitarViaje(usuarioId, origen, destino);

        System.out.println("\nConductor asignado:");
        System.out.println("  " + viaje.getConductor());
        System.out.println("Ruta encontrada:");
        System.out.println("  " + formatearRuta(viaje.getRuta()));
        System.out.println("Distancia total: " + viaje.getDistancia() + " km");
        System.out.println("Costo total del viaje: $" + String.format("%.2f", viaje.getCosto()));
        System.out.println("=========================");
        System.out.println("VIAJE REGISTRADO");
        System.out.println("ID del viaje: " + viaje.getIdViaje());
        System.out.println("Usuario: " + viaje.getUsuario().getId());
        System.out.println("Conductor: " + viaje.getConductor().getId());
        System.out.println("Estado: " + viaje.getEstado());
        System.out.println("=========================");
    }

    private void menuViajes() {
        System.out.println("\n--- CONSULTAR VIAJES ---");
        System.out.println("1. Ver viajes activos (en curso/asignados)");
        System.out.println("2. Completar un viaje");
        System.out.println("3. Ver todos los viajes");
        int op = input.leerEntero("Opcion: ");

        switch (op) {
            case 1 -> {
                List<Viaje> activos = viajeService.listarViajesActivos();
                if (activos.isEmpty()) System.out.println("No hay viajes activos.");
                else activos.forEach(System.out::println);
            }
            case 2 -> {
                int idViaje = input.leerEntero("ID del viaje a completar: ");
                Viaje v = viajeService.completarViaje(idViaje);
                System.out.println("Viaje #" + v.getIdViaje() + " completado. Conductor reincorporado al final de la cola.");
            }
            case 3 -> {
                List<Viaje> todos = viajeService.listarTodosLosViajes();
                if (todos.isEmpty()) System.out.println("Aun no se han registrado viajes.");
                else todos.forEach(System.out::println);
            }
            default -> System.out.println("Opcion invalida.");
        }
    }

    private void opcionHistorialUsuario() {
        int usuarioId = input.leerEntero("\nIngrese ID del usuario: ");
        if (!usuarioService.existeUsuario(usuarioId)) {
            System.out.println("El usuario no existe.");
            return;
        }
        List<Viaje> historial = viajeService.obtenerHistorialUsuario(usuarioId);
        if (historial.isEmpty()) {
            System.out.println("Este usuario aun no tiene viajes en su historial.");
        } else {
            System.out.println("--- HISTORIAL DE VIAJES (Mas reciente primero - Stack) ---");
            for (Viaje v : historial) {
                System.out.println(v);
            }
        }
    }

    private void opcionConductoresDisponibles() {
        List<Conductor> cola = conductorService.verColaDisponibles();
        System.out.println("\n--- COLA DE CONDUCTORES DISPONIBLES (Orden FIFO) ---");
        if (cola.isEmpty()) {
            System.out.println("No hay conductores conectados en este momento.");
        } else {
            int turno = 1;
            for (Conductor c : cola) {
                System.out.println(turno++ + ". " + c);
            }
        }
    }

    private void opcionUltimasOperaciones() {
        System.out.println("\n--- ULTIMAS OPERACIONES (Stack) ---");
        List<String> ops = auditoriaService.obtenerUltimasOperaciones(10);
        if (ops.isEmpty()) System.out.println("Sin operaciones registradas.");
        else ops.forEach(System.out::println);
    }

    private void opcionReportes() {
        System.out.println("\n--- REPORTES Y ESTADISTICAS ---");
        System.out.println("Usuarios registrados: " + usuarioService.listarUsuarios().size());
        System.out.println("Conductores totales: " + conductorService.listarTodos().size());
        System.out.println("Conductores en cola disponible: " + conductorService.verColaDisponibles().size());
        System.out.println("Viajes totales registrados: " + viajeService.listarTodosLosViajes().size());
        System.out.println("Viajes activos ahora: " + viajeService.listarViajesActivos().size());
        System.out.println("Distancia total acumulada (completados): " + viajeService.calcularDistanciaTotalRecorrida() + " km");
        System.out.println("Ingresos totales generados (completados): $" + String.format("%.2f", viajeService.calcularIngresosTotales()));
        System.out.println("Operaciones auditadas: " + auditoriaService.totalOperaciones());
    }

    private String formatearRuta(List<Ubicacion> ruta) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ruta.size(); i++) {
            sb.append(ruta.get(i).getNombre());
            if (i < ruta.size() - 1) sb.append(" -> ");
        }
        return sb.toString();
    }
}
