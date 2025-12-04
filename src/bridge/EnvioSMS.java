package bridge;

/**
 * Implementación concreta del Bridge para envío por SMS
 */
public class EnvioSMS implements ImplementadorEnvio {
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("  📱 Enviando SMS a: " + destinatario);
        System.out.println("     Mensaje: " + mensaje);
        System.out.println("     Estado: SMS entregado");
    }

    @Override
    public String getMetodoEnvio() {
        return "SMS";
    }
}

