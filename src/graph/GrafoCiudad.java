package graph;

/**
 * Representa el mapa de la ciudad como un grafo ponderado no dirigido.
 * Usa un HashMap de ubicaciones y un HashMap anidado para almacenar vecinos y distancias en km.
 */

import model.Ubicacion;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class GrafoCiudad {
    private HashMap<String, Ubicacion> ubicaciones;
    private HashMap<String, HashMap<String, Double>> adyacencias;

    public GrafoCiudad(){
        this.ubicaciones = new HashMap<>();
        this.adyacencias = new HashMap<>();
    }

    public void agregarUbicacion(Ubicacion ubicacion){
        if (ubicacion == null){
            throw new IllegalArgumentException("La ubicacion no puede ser nula.");
        }

        String id = ubicacion.getId().trim().toUpperCase();

        if (ubicaciones.containsKey(id)){
            throw new IllegalArgumentException("Ya existe una ubicacion con el ID: "+ id);
        }
        ubicaciones.put(id, ubicacion);
        adyacencias.putIfAbsent(id,new HashMap<>());
    }

    /**
            * Registra una calle bidireccional entre dos ubicaciones existentes.
            * @param origenId ID del punto de partida.
            * @param destinoId ID del punto de llegada.
            * @param distancia Peso de la arista en kilometros (debe ser >= 0).
            */
    public void agregarConexion(String origenId, String destinoId, double distancia){
        if (origenId == null || destinoId == null){
            throw new IllegalArgumentException("Los IDs no pueden ser nulos");
        }
        String origen = origenId.trim().toUpperCase();
        String destino = destinoId.trim().toUpperCase();

        if (!existeUbicacion(origenId) || !existeUbicacion(destinoId)){
            throw new IllegalArgumentException("Una o ambas rutas no existen en el mapa");
        }

        if (origen.equals(destino)){
            throw new IllegalArgumentException("No se puede conectar la misma ubicacion");
        }
        if (distancia < 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa");
        }
        adyacencias.get(origen).put(destino, distancia);
        adyacencias.get(destino).put(origen, distancia);
    }

    public HashMap<String, Double> obtenerVecinos(String id) {
        if (id == null) {
            return new HashMap<>();
        }
        return adyacencias.getOrDefault(id.trim().toUpperCase(), new HashMap<>());
    }

    public boolean existeUbicacion( String id){
        if (id == null) return  false;
        return ubicaciones.containsKey(id.trim().toUpperCase());
    }

    public Ubicacion obtenerUbicacion(String id){
        if (id == null) return null;
        return ubicaciones.get(id.trim().toUpperCase());
    }
    public Collection<Ubicacion> obtenerTodasUbicaciones(){
        return ubicaciones.values();
    }

    public String mostrarMapaTexto() {
        StringBuilder sb = new StringBuilder("=== MAPA DE LA CIUDAD ===\n");
        for (Ubicacion u : ubicaciones.values()) {
            sb.append(u.getId()).append(" (").append(u.getNombre()).append(") -> ");
            HashMap<String, Double> vecinos = adyacencias.get(u.getId());
            if (vecinos == null || vecinos.isEmpty()) {
                sb.append("Sin conexiones");
            } else {
                for (Map.Entry<String, Double> e : vecinos.entrySet()) {
                    sb.append("[").append(e.getKey()).append(": ").append(e.getValue()).append(" km] ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }


}
