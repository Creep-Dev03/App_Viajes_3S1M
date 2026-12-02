package graph;

import java.util.*;

import model.Ubicacion;

public class DijkstraEngine {

    public ResultadoRuta calcularRutaMasCorta(GrafoCiudad grafo, String origenId, String destinoId) {
       if (origenId == null || destinoId == null){
           throw new IllegalArgumentException("Los ids no puede ser nulos");
       }

        String origen = origenId.trim().toUpperCase();
        String destino = destinoId.trim().toUpperCase();

        if (!grafo.existeUbicacion(origen) || !grafo.existeUbicacion(destino)) {
            throw new IllegalArgumentException("El origen o el destino no existen en el mapa.");
        }

        HashMap<String, Double> distancias = new HashMap<>();
        HashMap<String, String> predecesores = new HashMap<>();
        HashSet<String> visitados = new HashSet<>();

        // TODO 1: Recorre grafo.obtenerTodasUbicaciones() y pon todas en distancias
        for (Ubicacion u : grafo.obtenerTodasUbicaciones()){
            //inicia nodos con distancia infinita
            distancias.put(u.getId(),Double.POSITIVE_INFINITY);
        }

        distancias.put(origen, 0.0); //sobreescribe el  origen con distancia 0.0


        // TODO 2: Ciclo while(true)
            while (true){
                String nodoActual = null;
                double menorDistancia = Double.POSITIVE_INFINITY;
                //recorremos cada ubicacion no visitada buscando un valor menor en distancia
                for (String id : distancias.keySet()){
                    //verificamos que no haya sido visitada la ubicacion
                    if (visitados.contains(id)){
                        continue;
                    }
                    //si encontramos el menor valor, lo asignamos a nodo actual y su distancia
                    if (distancias.get(id) < menorDistancia) {
                        menorDistancia = distancias.get(id);
                        nodoActual = id;
                    }
                }
                //si no encontramos el nodo salimos del while
                if (nodoActual == null){
                    break;
                }
                //encontramos la ruta más corta sin revisar vecinos
                if (nodoActual.equals(destino)){
                    break;
                }
                visitados.add(nodoActual); //en caso de no ser = a destino lo añadimos al nodo actual

                // TODO 3 (dentro del mismo while): Relajar vecinos de 'actual'
                //recorrer cada vecino para saber si es la distancia más corta
                for (Map.Entry<String, Double> vecino : grafo.obtenerVecinos(nodoActual).entrySet()){
                    //por cada vecino obtener su valor
                    String idVecino = vecino.getKey();
                    double distanciaCalle = vecino.getValue();
                    if (visitados.contains(idVecino)){
                        continue; //si ya lo vimos saltamos el for
                    }
                    //suma de donde se esta en este momento más la calle del vecino
                    double nuevaDistancia = distancias.get(nodoActual) + distanciaCalle;

                    //si es más pequeño entonces actualizamos distancias y predecesores
                    if (nuevaDistancia < distancias.get(idVecino)){
                        distancias.put(idVecino, nuevaDistancia);
                        predecesores.put(idVecino,nodoActual);
                    }
                }
            }

        // TODO 4: Reconstruir la ruta
        if (distancias.get(destino) == Double.POSITIVE_INFINITY){
            return  new ResultadoRuta(new ArrayList<>(),0.0, false);
        }
        List<Ubicacion> ruta = new ArrayList<>();
        String pasoActual = destino;
         while (pasoActual != null){
             ruta.add(grafo.obtenerUbicacion(pasoActual));
             pasoActual = predecesores.get((pasoActual));
         }
        Collections.reverse(ruta);
         return new ResultadoRuta(ruta, distancias.get(destino),true);
    }
}
