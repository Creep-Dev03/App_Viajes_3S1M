package graph;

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
