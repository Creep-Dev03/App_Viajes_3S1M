package util;

import graph.GrafoCiudad;
import model.Conductor;
import model.EstadoConductor;
import model.Ubicacion;
import model.Usuario;
import service.AuditoriaService;
import service.ConductorService;
import service.UsuarioService;

public class DataSeeder {

    public static void cargarDatosIniciales(GrafoCiudad grafo, UsuarioService usuarioService,
                                            ConductorService conductorService, AuditoriaService auditoriaService) {
        // 1. Ubicaciones base (Tabla del Modulo 3)
        grafo.agregarUbicacion(new Ubicacion("A", "Centro"));
        grafo.agregarUbicacion(new Ubicacion("B", "Hospital"));
        grafo.agregarUbicacion(new Ubicacion("C", "Universidad"));
        grafo.agregarUbicacion(new Ubicacion("D", "Aeropuerto"));
        grafo.agregarUbicacion(new Ubicacion("E", "Parque"));
        grafo.agregarUbicacion(new Ubicacion("F", "Terminal"));
        grafo.agregarUbicacion(new Ubicacion("G", "Mercado"));

        // 2. Conexiones bidireccionales (11 aristas)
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

        // 3. Usuarios de prueba (Verifica el orden de parametros con Ctrl + P en IntelliJ)
        usuarioService.registrarUsuario(new Usuario(1001, "Ana Lopez", "6241001122", "ana@correo.com"));
        usuarioService.registrarUsuario(new Usuario(1002, "Carlos Ruiz", "6242003344", "carlos@correo.com"));
        usuarioService.registrarUsuario(new Usuario(1003, "Sofia Mendez", "6243005566", "sofia@correo.com"));

// 4. Conductores de prueba (501 y 502 entran en orden FIFO a la cola)
        conductorService.registrarConductor(new Conductor(501, "Homero Simpson", "6245011111", "Nissan Versa", "ABC-123"));
        conductorService.registrarConductor(new Conductor(502, "Marge Bouvier", "6245022222", "Toyota Yaris", "XYZ-789"));
        conductorService.registrarConductor(new Conductor(503, "Ned Flanders", "6245033333", "Chevrolet Aveo", "DEF-456"));

        conductorService.conectarConductor(501);
        conductorService.conectarConductor(502);

        conductorService.conectarConductor(501);
        conductorService.conectarConductor(502);

        auditoriaService.registrarOperacion("Sistema iniciado con datos de prueba (A-G, 3 usuarios, 3 conductores)");
    }
}
