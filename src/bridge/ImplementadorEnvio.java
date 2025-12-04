package bridge;

/**
 * Interfaz Implementador del patrón Bridge
 * Define los métodos para diferentes formas de envío
 */
public interface ImplementadorEnvio {
    /**
     * Envía un mensaje usando el método específico de implementación
     */
    void enviar(String mensaje, String destinatario);

    /**
     * Obtiene el nombre del método de envío
     */
    String getMetodoEnvio();
}

