package model;

import java.util.List;

public class Viaje {
    private int idViaje;
    private Usuario usuario;
    private Conductor conductor;
    private Ubicacion origen;
    private Ubicacion destino;
    private List<Ubicacion> ruta;
    private double distancia;
    private EstadoViaje estado;

    public Viaje(int idViaje, Usuario usuario, Conductor conductor, Ubicacion origen, Ubicacion destino, List<Ubicacion> ruta, double distancia){
        this.idViaje = idViaje;
        this.usuario = usuario;
        this.conductor = conductor;
        this.origen = origen;
        this.destino = destino;
        this.ruta = ruta;
        this.distancia = distancia;
        this.estado = EstadoViaje.ASIGNADO;
    }

    public int getIdViaje() {
        return idViaje;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public List<Ubicacion> getRuta() {
        return ruta; //modificar xd
    }

    public double getDistancia() {
        return distancia; //modificar
    }

    public EstadoViaje getEstado() {
        return estado;
    }

    public void setEstado(EstadoViaje estado) {
        this.estado = estado;
    }

    private String formatearRuta() {
        if (ruta == null || ruta.isEmpty()) return "Sin ruta";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ruta.size(); i++) {
            sb.append(ruta.get(i).getNombre());
            if (i < ruta.size() - 1) sb.append(" -> ");
        }
        return sb.toString();
    }


    @Override
    public String toString() {
        return "Viaje #" + idViaje +
                " | Usuario: " + usuario.getNombre() +
                " | Conductor: " + conductor.getNombre() +
                " | Origen: " + origen.getNombre() +
                " | Destino: " + destino.getNombre() +
                " | Ruta: " + formatearRuta() +
                " | Distancia: " + distancia + " km" +
                " | Estado: " + estado;
    }
}
