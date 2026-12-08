/**
 * Punto de entrada de la aplicacion. Inicializa el grafo, los servicios,
 * ejecuta la precarga de datos y lanza el menu interactivo en consola.
 */

import graph.DijkstraEngine;
import graph.GrafoCiudad;
import service.AuditoriaService;
import service.ConductorService;
import service.UsuarioService;
import service.ViajeService;
import ui.MenuConsola;
import util.DataSeeder;

public class Main {
    public static void main(String[] args) {
        GrafoCiudad grafo = new GrafoCiudad();
        DijkstraEngine dijkstra = new DijkstraEngine();
        UsuarioService usuarioService = new UsuarioService();
        ConductorService conductorService = new ConductorService();
        AuditoriaService auditoriaService = new AuditoriaService();
        ViajeService viajeService = new ViajeService(
                grafo, dijkstra, usuarioService, conductorService, auditoriaService
        );

        DataSeeder.cargarDatosIniciales(grafo, usuarioService, conductorService, auditoriaService);

        MenuConsola menu = new MenuConsola(
                grafo, dijkstra, usuarioService, conductorService, viajeService, auditoriaService
        );
        menu.iniciar();
    }
}
