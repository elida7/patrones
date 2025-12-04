package bridge;

/**
 * Implementación concreta de Notificacion - Tipo Promocional
 */
public class NotificacionPromocional extends Notificacion {
    public NotificacionPromocional(ImplementadorEnvio implementadorEnvio) {
        super(implementadorEnvio, "Notificación Promocional");
    }

    @Override
    protected void prepararMensaje() {
        this.mensaje = "🎁 PROMO: " + mensajeBase;
    }

    public void setMensaje(String mensaje) {
        this.mensajeBase = mensaje;
    }
}

