package model;

/**
 * Clase base abstracta que encapsula los datos comunes de cualquier actor del sistema.
 */

public abstract class Persona {
    protected int id;
    protected String nombre;
    protected String telefono;

    public Persona(int id, String nombre, String telefono){
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
