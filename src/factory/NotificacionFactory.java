package factory;

import bridge.ImplementadorEnvio;
import bridge.Notificacion;
import bridge.NotificacionUrgente;
import bridge.NotificacionInformativa;
import bridge.NotificacionPromocional;

/**
 * Factory Method Pattern (Patrón Creacional)
 * Crea diferentes tipos de notificaciones sin exponer la lógica de creación
 */
public class NotificacionFactory {
    
    /**
     * Tipos de notificación disponibles
     */
    public enum TipoNotificacion {
        URGENTE,
        INFORMATIVA,
        PROMOCIONAL
    }

    /**
     * Factory Method que crea una notificación según el tipo especificado
     * 
     * @param tipo Tipo de notificación a crear
     * @param implementadorEnvio Método de envío a utilizar (Bridge)
     * @return Notificación creada
     */
    public static Notificacion crearNotificacion(TipoNotificacion tipo, ImplementadorEnvio implementadorEnvio) {
        switch (tipo) {
            case URGENTE:
                System.out.println("Factory: Creando notificación URGENTE");
                return new NotificacionUrgente(implementadorEnvio);
            
            case INFORMATIVA:
                System.out.println("Factory: Creando notificación INFORMATIVA");
                return new NotificacionInformativa(implementadorEnvio);
            
            case PROMOCIONAL:
                System.out.println("Factory: Creando notificación PROMOCIONAL");
                return new NotificacionPromocional(implementadorEnvio);
            
            default:
                throw new IllegalArgumentException("Tipo de notificación no válido: " + tipo);
        }
    }

    /**
     * Método sobrecargado que crea una notificación con mensaje predefinido
     */
    public static Notificacion crearNotificacion(TipoNotificacion tipo, ImplementadorEnvio implementadorEnvio, String mensaje) {
        Notificacion notificacion = crearNotificacion(tipo, implementadorEnvio);
        
        if (notificacion instanceof NotificacionUrgente) {
            ((NotificacionUrgente) notificacion).setMensaje(mensaje);
        } else if (notificacion instanceof NotificacionInformativa) {
            ((NotificacionInformativa) notificacion).setMensaje(mensaje);
        } else if (notificacion instanceof NotificacionPromocional) {
            ((NotificacionPromocional) notificacion).setMensaje(mensaje);
        }
        
        return notificacion;
    }
}

