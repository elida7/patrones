package observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Observable que implementa el patrón Observer
 * Permite que los objetos se suscriban y reciban notificaciones
 */
public class Observable {
    private List<Observer> observadores;
    private String estado;

    public Observable() {
        this.observadores = new ArrayList<>();
        this.estado = "";
    }

    /**
     * Agrega un observador a la lista
     */
    public void agregarObservador(Observer observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
            System.out.println("Observador agregado: " + observador.getNombre());
        }
    }

    /**
     * Elimina un observador de la lista
     */
    public void eliminarObservador(Observer observador) {
        observadores.remove(observador);
        System.out.println("Observador eliminado: " + observador.getNombre());
    }

    /**
     * Notifica a todos los observadores sobre un cambio
     */
    public void notificarObservadores(String mensaje) {
        this.estado = mensaje;
        System.out.println("\n=== Notificando a " + observadores.size() + " observador(es) ===");
        for (Observer observador : observadores) {
            observador.actualizar(mensaje);
        }
    }

    public String getEstado() {
        return estado;
    }

    public int getCantidadObservadores() {
        return observadores.size();
    }
}

