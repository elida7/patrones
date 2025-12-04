package observer;

/**
 * Clase concreta que implementa Observer
 * Representa un usuario que puede recibir notificaciones
 */
public class Usuario implements Observer {
    private String nombre;
    private String email;

    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("[" + nombre + "] Notificación recibida: " + mensaje);
        System.out.println("  -> Enviando a: " + email);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
}

