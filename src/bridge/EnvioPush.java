package bridge;

/**
 * Implementación concreta del Bridge para envío por Push Notification
 */
public class EnvioPush implements ImplementadorEnvio {
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("  🔔 Enviando PUSH a: " + destinatario);
        System.out.println("     Notificación: " + mensaje);
        System.out.println("     Estado: Push notification enviada");
    }

    @Override
    public String getMetodoEnvio() {
        return "Push Notification";
    }
}

