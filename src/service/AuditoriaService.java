package service;

/**
 * Bitacora del sistema respaldada por una pila (Stack) que registra las acciones
 * con marca de tiempo para consultar siempre las ultimas operaciones primero.
 */

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class AuditoriaService {
    private Stack<String> pilaOperaciones;
    private DateTimeFormatter formatoHora;

    public AuditoriaService() {
        this.pilaOperaciones = new Stack<>();
        this.formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
    }

    public void registrarOperacion(String detalle) {
        String hora = LocalTime.now().format(formatoHora);
        pilaOperaciones.push("[" + hora + "] " + detalle);
    }

    // Devuelve las N operaciones mas recientes sin borrar la pila
    public List<String> obtenerUltimasOperaciones(int cantidad) {
        List<String> recientes = new ArrayList<>();
        int limite = Math.max(0, pilaOperaciones.size() - cantidad);

        for (int i = pilaOperaciones.size() - 1; i >= limite; i--) {
            recientes.add(pilaOperaciones.get(i));
        }
        return recientes;
    }

    public int totalOperaciones() {
        return pilaOperaciones.size();
    }
}