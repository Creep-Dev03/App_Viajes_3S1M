package model;

/**
 * Representa a un pasajero registrado que puede solicitar viajes y consultar su historial.
 */

public class Usuario extends Persona{
    private String correo;

    public Usuario(int id, String nombre, String telefono, String correo) {
        super(id, nombre, telefono);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Tel: " + telefono + " | Correo: " + correo;
    }
}
