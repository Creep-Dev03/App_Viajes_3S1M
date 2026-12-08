package service;

/**
 * Orquesta el ciclo de vida de los viajes: valida datos, consulta a DijkstraEngine,
 * asigna conductor desde ConductorService y apila historiales en orden LIFO.
 */

import graph.DijkstraEngine;
import graph.GrafoCiudad;
import graph.ResultadoRuta;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import model.Conductor;
import model.EstadoViaje;
import model.Ubicacion;
import model.Usuario;
import model.Viaje;

public class ViajeService {
    private static final double TARIFA_BASE = 20.0;
    private static final double COSTO_POR_KM = 8.5;
    private GrafoCiudad grafo;
    private DijkstraEngine dijkstra;
    private UsuarioService usuarioService;
    private ConductorService conductorService;
    private AuditoriaService auditoriaService;

    private List<Viaje> viajesRegistrados;
    private int siguienteIdViaje;

    public ViajeService(GrafoCiudad grafo, DijkstraEngine dijkstra,
                        UsuarioService usuarioService, ConductorService conductorService,
                        AuditoriaService auditoriaService) {
        this.grafo = grafo;
        this.dijkstra = dijkstra;
        this.usuarioService = usuarioService;
        this.conductorService = conductorService;
        this.auditoriaService = auditoriaService;
        this.viajesRegistrados = new ArrayList<>();
        this.siguienteIdViaje = 1;
    }

    public Viaje solicitarViaje(int usuarioId, String origenId, String destinoId) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);

        if (usuario == null) {
            throw new IllegalArgumentException("No existe un usuario con ID: " + usuarioId);
        }

        String origen = origenId.trim().toUpperCase();
        String destino = destinoId.trim().toUpperCase();

        if (!grafo.existeUbicacion(origen) || !grafo.existeUbicacion(destino)) {
            throw new IllegalArgumentException("El origen o el destino no existen en el mapa.");
        }
        if (origen.equals(destino)) {
            throw new IllegalArgumentException("El origen y el destino no pueden ser el mismo punto.");
        }

        // 1. Calcular ruta optima con Dijkstra
        ResultadoRuta resultado = dijkstra.calcularRutaMasCorta(grafo, origen, destino);
        if (!resultado.isExisteRuta()) {
            throw new IllegalStateException("No existe una ruta disponible entre " + origen + " y " + destino + ".");
        }

        // 2. Obtener primer conductor disponible de la cola FIFO
        Conductor conductor = conductorService.asignarSiguienteConductor();
        if (conductor == null) {
            throw new IllegalStateException("No hay conductores disponibles en este momento.");
        }

        double distancia = resultado.getDistanciaTotal();
        double costo = TARIFA_BASE + (distancia * COSTO_POR_KM);

        // 3. Crear viaje con los 8 atributos exactos de la rubrica
        Viaje nuevoViaje = new Viaje(
                siguienteIdViaje++,
                usuario,
                conductor,
                grafo.obtenerUbicacion(origen),
                grafo.obtenerUbicacion(destino),
                resultado.getRuta(),
                distancia,
                costo
        );
        nuevoViaje.setEstado(EstadoViaje.ASIGNADO);

        viajesRegistrados.add(nuevoViaje);
        auditoriaService.registrarOperacion("Viaje #" + nuevoViaje.getIdViaje() + " asignado (" + origen + " -> " + destino + ")");
        return nuevoViaje;
    }

    public Viaje completarViaje(int viajeId) {
        Viaje viaje = buscarPorId(viajeId);
        if (viaje == null) {
            throw new IllegalArgumentException("No se encontro el viaje #" + viajeId);
        }
        if (viaje.getEstado() == EstadoViaje.COMPLETADO || viaje.getEstado() == EstadoViaje.CANCELADO) {
            throw new IllegalStateException("El viaje #" + viajeId + " ya fue finalizado.");
        }

        viaje.setEstado(EstadoViaje.COMPLETADO);
        // Al terminar el viaje, el conductor vuelve al final de la cola FIFO
        conductorService.liberarConductor(viaje.getConductor());

        auditoriaService.registrarOperacion("Viaje #" + viaje.getIdViaje() + " completado");
        return viaje;
    }

    public Viaje buscarPorId(int id) {
        for (Viaje v : viajesRegistrados) {
            if (v.getIdViaje() == id) {
                return v;
            }
        }
        return null;
    }

    /**
     * Filtra los viajes de un usuario y los apila en un Stack para devolverlos
     * del mas reciente al mas antiguo (LIFO).
     */
    public List<Viaje> obtenerHistorialUsuario(int usuarioId) {
        Stack<Viaje> pilaHistorial = new Stack<>();
        for (Viaje v : viajesRegistrados) {
            if (v.getUsuario().getId() == usuarioId) {
                pilaHistorial.push(v);
            }
        }

        List<Viaje> historialOrdenado = new ArrayList<>();
        while (!pilaHistorial.isEmpty()) {
            historialOrdenado.add(pilaHistorial.pop());
        }
        return historialOrdenado;
    }

    public List<Viaje> obtenerHistorialConductor(int conductorId) {
        Stack<Viaje> pilaConductor = new Stack<>();
        for (Viaje v : viajesRegistrados) {
            if (v.getConductor().getId() == conductorId) {
                pilaConductor.push(v);
            }
        }

        List<Viaje> historialOrdenado = new ArrayList<>();
        while (!pilaConductor.isEmpty()) {
            historialOrdenado.add(pilaConductor.pop());
        }
        return historialOrdenado;
    }

    public int contarViajesUsuario(int usuarioId) {
        int contador = 0;
        for (Viaje v : viajesRegistrados) {
            if (v.getUsuario().getId() == usuarioId && v.getEstado() == EstadoViaje.COMPLETADO) {
                contador++;
            }
        }
        return contador;
    }

    public List<Viaje> listarViajesActivos() {
        List<Viaje> activos = new ArrayList<>();
        for (Viaje v : viajesRegistrados) {
            if (v.getEstado() == EstadoViaje.ASIGNADO || v.getEstado() == EstadoViaje.EN_CURSO) {
                activos.add(v);
            }
        }
        return activos;
    }

    public List<Viaje> listarTodosLosViajes() {
        return new ArrayList<>(viajesRegistrados);
    }

    public double calcularDistanciaTotalRecorrida() {
        double totalKm = 0.0;
        for (Viaje v : viajesRegistrados) {
            if (v.getEstado() == EstadoViaje.COMPLETADO) {
                totalKm += v.getDistancia();
            }
        }
        return totalKm;
    }

    public double calcularIngresosTotales() {
        double totalIngresos = 0.0;
        for (Viaje v : viajesRegistrados) {
            if (v.getEstado() == EstadoViaje.COMPLETADO) {
                totalIngresos += v.getCosto();
            }
        }
        return totalIngresos;
    }



}