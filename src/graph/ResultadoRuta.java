package graph;

/**
 * Encapsula el resultado de ejecutar el algoritmo de Dijkstra entre dos ubicaciones.
 * Almacena la secuencia ordenada de nodos, la distancia total en kilometros
 * y una bandera que indica si existe un camino valido entre origen y destino.
 */

import java.util.List;
import model.Ubicacion;

public class ResultadoRuta {
    private List<Ubicacion> ruta;
    private double distanciaTotal;
    private boolean existeRuta;

    public ResultadoRuta(List<Ubicacion> ruta, double distanciaTotal, boolean existeRuta) {
        this.ruta = ruta;
        this.distanciaTotal = distanciaTotal;
        this.existeRuta = existeRuta;
    }

    public List<Ubicacion> getRuta() {
        return ruta;
    }

    public double getDistanciaTotal() {
        return distanciaTotal;
    }

    public boolean isExisteRuta() {
        return existeRuta;
    }
}
