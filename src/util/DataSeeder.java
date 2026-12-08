package util;

/**
 * Carga automaticamente las ubicaciones base (A-G), las 11 conexiones bidireccionales,
 * usuarios de prueba y conductores iniciales en la cola al arrancar el sistema.
 */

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
        grafo.agregarUbicacion(new Ubicacion("B", "IMSS"));
        grafo.agregarUbicacion(new Ubicacion("C", "Ites los Cabos"));
        grafo.agregarUbicacion(new Ubicacion("D", "Aeropuerto"));
        grafo.agregarUbicacion(new Ubicacion("E", "Parque de villas"));
        grafo.agregarUbicacion(new Ubicacion("F", "Soriana"));
        grafo.agregarUbicacion(new Ubicacion("G", "Chedraui"));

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
        usuarioService.registrarUsuario(new Usuario(1, "Francisco Villanueva", "6241001122", "FV@correo.com"));
        usuarioService.registrarUsuario(new Usuario(2, "Carlos tenoshi", "6242003344", "carlosTeno@correo.com"));
        usuarioService.registrarUsuario(new Usuario(3, "tralalero tralala", "6243005566", "brainrot@correo.com"));

// 4. Conductores de prueba (501 y 502 entran en orden FIFO a la cola)
        conductorService.registrarConductor(new Conductor(501, "Hugo gamez", "6245011111", "Nissan Versa", "ABC-123"));
        conductorService.registrarConductor(new Conductor(502, "Damian Salinas", "6245022222", "Toyota Yaris", "XYZ-789"));
        conductorService.registrarConductor(new Conductor(503, "Cristopher Usiel", "6245033333", "Totoya viejo", "DEF-677"));

        conductorService.conectarConductor(501);
        conductorService.conectarConductor(502);

        conductorService.conectarConductor(501);
        conductorService.conectarConductor(502);

        auditoriaService.registrarOperacion("Sistema iniciado con datos de prueba (A-G, 3 usuarios, 3 conductores)");
    }
}
