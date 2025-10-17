package com.blautech.empleados.exception;

/**
 * Excepción personalizada para errores de negocio.
 * Se utiliza para comunicar fallos controlados desde la capa de servicio
 * hacia las capas superiores (como el Action).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
