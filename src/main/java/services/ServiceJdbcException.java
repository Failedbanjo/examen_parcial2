package services;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
public class ServiceJdbcException extends RuntimeException {
    public ServiceJdbcException(String message) { super(message); }
    public ServiceJdbcException(String message, Throwable cause) { super(message, cause); }
}