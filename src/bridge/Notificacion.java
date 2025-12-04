package bridge;

/**
 * Clase de abstracción del patrón Bridge
 * Separa la notificación de su método de envío
 */
public abstract class Notificacion {
    protected ImplementadorEnvio implementadorEnvio;
    protected String tipo;
    protected String mensajeBase;
    protected String mensaje;

    public Notificacion(ImplementadorEnvio implementadorEnvio, String tipo) {
        this.implementadorEnvio = implementadorEnvio;
        this.tipo = tipo;
        this.mensajeBase = "";
        this.mensaje = "";
    }

    /**
     * Método template que define el proceso de envío
     */
    public void enviar(String destinatario) {
        System.out.println("\n--- Enviando " + tipo + " por " + implementadorEnvio.getMetodoEnvio() + " ---");
        prepararMensaje();
        implementadorEnvio.enviar(mensaje, destinatario);
    }

    /**
     * Método abstracto que cada tipo de notificación debe implementar
     */
    protected abstract void prepararMensaje();

    public String getTipo() {
        return tipo;
    }

    public void setImplementadorEnvio(ImplementadorEnvio implementadorEnvio) {
        this.implementadorEnvio = implementadorEnvio;
    }
}

