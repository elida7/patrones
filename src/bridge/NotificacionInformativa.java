package bridge;

/**
 * Implementación concreta de Notificacion - Tipo Informativa
 */
public class NotificacionInformativa extends Notificacion {
    public NotificacionInformativa(ImplementadorEnvio implementadorEnvio) {
        super(implementadorEnvio, "Notificación Informativa");
    }

    @Override
    protected void prepararMensaje() {
        this.mensaje = "ℹ️ INFO: " + mensajeBase;
    }

    public void setMensaje(String mensaje) {
        this.mensajeBase = mensaje;
    }
}

