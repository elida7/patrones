package bridge;

/**
 * Implementación concreta del Bridge para envío por Email
 */
public class EnvioEmail implements ImplementadorEnvio {
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("  📧 Enviando EMAIL a: " + destinatario);
        System.out.println("     Contenido: " + mensaje);
        System.out.println("     Estado: Email enviado exitosamente");
    }

    @Override
    public String getMetodoEnvio() {
        return "Email";
    }
}

