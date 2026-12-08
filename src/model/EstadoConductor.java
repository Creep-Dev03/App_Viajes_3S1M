package model;

/**
 * Define los estados operativos de un conductor (DISPONIBLE, OCUPADO, DESCONECTADO)
 * para regular su ingreso y salida en la cola de asignacion FIFO.
 */

public enum EstadoConductor {
    DISPONIBLE,
    OCUPADO,
    DESCONECTADO
}
