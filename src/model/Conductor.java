package model;

/**
 * Representa a un chofer registrado con su vehiculo y estado operativo en la plataforma.
 */

public class Conductor extends  Persona {
    private String vehiculo;
    private String placas;
    private EstadoConductor estado;

    public Conductor(int id, String nombre, String telefono, String vehiculo, String placas) {
        super(id, nombre, telefono);
        this.vehiculo = vehiculo;
        this.placas = placas;
        this.estado = EstadoConductor.DESCONECTADO;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public String getPlacas() {
        return placas;
    }

    public EstadoConductor getEstado() {
        return estado;
    }

    public void setEstado(EstadoConductor estado) {
        this.estado = estado;
    }

    //Para imprimir (posibles cambios)
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | estado: " + estado +" | Tel: " + telefono + " | vehiculo: " + vehiculo + " | placas: " + placas ;
    }
}
