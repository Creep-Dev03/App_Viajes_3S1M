package service;

/**
 * Administra el catalogo general de conductores (ArrayList) y la fila de turnos
 * disponibles bajo el principio FIFO (Queue implementada con LinkedList).
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import model.Conductor;
import model.EstadoConductor;

public class ConductorService {
    private List<Conductor> conductores;
    private Queue<Conductor> colaDisponibles;

    public ConductorService() {
        this.conductores = new ArrayList<>();
        this.colaDisponibles = new LinkedList<>();
    }

    public void registrarConductor(Conductor conductor) {
        if (conductor == null) {
            throw new IllegalArgumentException("El conductor no puede ser nulo.");
        }
        if (buscarPorId(conductor.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un conductor con el ID: " + conductor.getId());
        }
        conductores.add(conductor);
    }

    public Conductor buscarPorId(int id) {
        for (Conductor c : conductores) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    /**
     * Cambia el estado del conductor a DISPONIBLE y lo forma al final de la cola (.offer).
     */
    public void conectarConductor(int id) {
        Conductor c = buscarPorId(id);
        if (c == null) {
            throw new IllegalArgumentException("Conductor no encontrado: " + id);
        }
        if (c.getEstado() == EstadoConductor.DISPONIBLE) {
            return;
        }
        if (c.getEstado() == EstadoConductor.OCUPADO) {
            throw new IllegalStateException("El conductor ya tiene un viaje en curso.");
        }
        c.setEstado(EstadoConductor.DISPONIBLE);
        colaDisponibles.offer(c);
    }

    /**
     * Extrae al conductor que lleva mas tiempo esperando al frente de la cola (.poll).
     * @return Conductor asignado, o null si la cola esta vacia.
     */
    public Conductor asignarSiguienteConductor() {
        Conductor asignado = colaDisponibles.poll();
        if (asignado != null) {
            asignado.setEstado(EstadoConductor.OCUPADO);
        }
        return asignado;
    }

    /**
     * Marca al conductor como DISPONIBLE al finalizar un viaje y lo reincorpora al final de la fila.
     */
    public void liberarConductor(Conductor conductor) {
        if (conductor == null) return;
        conductor.setEstado(EstadoConductor.DISPONIBLE);
        if (!colaDisponibles.contains(conductor)) {
            colaDisponibles.offer(conductor);
        }
    }

    public void desconectarConductor(int id) {
        Conductor c = buscarPorId(id);
        if (c == null) {
            throw new IllegalArgumentException("Conductor no encontrado: " + id);
        }
        if (c.getEstado() == EstadoConductor.OCUPADO) {
            throw new IllegalStateException("No se puede desconectar durante un viaje activo.");
        }
        c.setEstado(EstadoConductor.DESCONECTADO);
        colaDisponibles.remove(c);
    }

    public List<Conductor> listarTodos() {
        return new ArrayList<>(conductores);
    }

    public List<Conductor> verColaDisponibles() {
        return new ArrayList<>(colaDisponibles);
    }
}