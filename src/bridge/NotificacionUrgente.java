package bridge;

/**
 * Implementación concreta de Notificacion - Tipo Urgente
 */
public class NotificacionUrgente extends Notificacion {
    public NotificacionUrgente(ImplementadorEnvio implementadorEnvio) {
        super(implementadorEnvio, "Notificación Urgente");
    }

    @Override
    protected void prepararMensaje() {
        this.mensaje = "🚨 URGENTE: " + mensajeBase;
    }

    public void setMensaje(String mensaje) {
        this.mensajeBase = mensaje;
    }
}

