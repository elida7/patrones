package observer;

/**
 * Interfaz Observer del patrón Observer
 * Define el método que debe implementar cualquier observador
 */
public interface Observer {
    /**
     * Método llamado cuando el observable notifica un cambio
     */
    void actualizar(String mensaje);

    /**
     * Obtiene el nombre del observador
     */
    String getNombre();
}

