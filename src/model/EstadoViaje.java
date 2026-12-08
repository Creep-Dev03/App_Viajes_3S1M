package model;

/**
 * Define las etapas del ciclo de vida de un viaje desde su solicitud
 * y asignacion hasta su finalizacion o cancelacion.
 */

public enum EstadoViaje {
    SOLICITADO,
    ASIGNADO,
    EN_CURSO,
    COMPLETADO,
    CANCELADO
}
