package model;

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
