package model;

/**
 * Representa un vertice o punto de interes dentro del grafo de la ciudad,
 * identificado por una clave unica (ej. "A") y su nombre descriptivo.
 */

public class Ubicacion {
    private String id;
    private String nombre;

    public Ubicacion(String id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return " Id: " + id + " | nombre: " + nombre;
    }
}
