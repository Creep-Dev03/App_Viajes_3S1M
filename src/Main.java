import graph.DijkstraEngine;
import graph.GrafoCiudad;
import graph.ResultadoRuta;
import model.Ubicacion;

public class Main {
    public static void main(String[] args) {
        GrafoCiudad grafo = new GrafoCiudad();
        DijkstraEngine dijkstra = new DijkstraEngine();

        // 1. Cargar las 7 ubicaciones base
        grafo.agregarUbicacion(new Ubicacion("A", "Centro"));
        grafo.agregarUbicacion(new Ubicacion("B", "Hospital"));
        grafo.agregarUbicacion(new Ubicacion("C", "Universidad"));
        grafo.agregarUbicacion(new Ubicacion("D", "Aeropuerto"));
        grafo.agregarUbicacion(new Ubicacion("E", "Parque"));
        grafo.agregarUbicacion(new Ubicacion("F", "Terminal"));
        grafo.agregarUbicacion(new Ubicacion("G", "Mercado"));

        // 2. Cargar las 11 conexiones bidireccionales
        grafo.agregarConexion("A", "B", 4);
        grafo.agregarConexion("A", "C", 2);
        grafo.agregarConexion("B", "C", 1);
        grafo.agregarConexion("B", "D", 5);
        grafo.agregarConexion("C", "D", 8);
        grafo.agregarConexion("C", "E", 12);
        grafo.agregarConexion("D", "E", 2);
        grafo.agregarConexion("D", "F", 6);
        grafo.agregarConexion("E", "F", 3);
        grafo.agregarConexion("E", "G", 4);
        grafo.agregarConexion("F", "G", 1);

        // 3. Imprimir mapa en texto
        //System.out.println(grafo.mostrarMapaTexto());

        // 4. Probar ruta optima de A (Centro) a E (Parque) -> Debe dar 10.0 km
        ResultadoRuta res = dijkstra.calcularRutaMasCorta(grafo, "A", "E");
        System.out.println("Existe ruta A -> E: " + res.isExisteRuta());
        System.out.println("Ruta optima: " + res.getRuta());
        System.out.println("Distancia total: " + res.getDistanciaTotal() + " km\n");

        // 5. Probar caso borde: nodo aislado sin calles
        grafo.agregarUbicacion(new Ubicacion("H", "Zona Industrial"));
        ResultadoRuta sinRuta = dijkstra.calcularRutaMasCorta(grafo, "A", "H");
        System.out.println("Existe ruta A -> H: " + sinRuta.isExisteRuta());
    }
}