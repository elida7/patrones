import java.util.Scanner;
import observer.Observable;
import observer.Observer;
import observer.Usuario;
import bridge.ImplementadorEnvio;
import bridge.EnvioEmail;
import bridge.EnvioSMS;
import bridge.EnvioPush;
import bridge.Notificacion;
import factory.NotificacionFactory;
import factory.NotificacionFactory.TipoNotificacion;

/**
 * Clase principal que demuestra el uso de tres patrones de diseño:
 * 1. Observer Pattern - Sistema de suscripción y notificaciones
 * 2. Bridge Pattern - Separación entre tipos de notificación y métodos de envío
 * 3. Factory Method Pattern - Creación de diferentes tipos de notificaciones
 * 
 * Versión interactiva con menú para probar cada patrón
 * 
 * @author Elida Cubaque
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  SISTEMA DE NOTIFICACIONES");
        System.out.println("  Patrones de Diseño - Elida Cubaque");
        System.out.println("==========================================\n");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    probarObserver();
                    break;
                case 2:
                    probarBridge();
                    break;
                case 3:
                    probarFactory();
                    break;
                case 4:
                    probarIntegrado();
                    break;
                case 0:
                    System.out.println("\n¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("\n❌ Opción no válida. Intente nuevamente.");
            }
            
            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        } while (opcion != 0);

        scanner.close();
    }

    /**
     * Muestra el menú principal
     */
    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Probar Patrón Observer");
        System.out.println("2. Probar Patrón Bridge");
        System.out.println("3. Probar Patrón Factory Method");
        System.out.println("4. Probar Integración Completa");
        System.out.println("0. Salir");
    }

    /**
     * Demuestra el patrón Observer
     */
    private static void probarObserver() {
        System.out.println("\n>>> PATRÓN OBSERVER <<<");
        System.out.println("Sistema de suscripción y notificaciones\n");

        Observable sistema = new Observable();

        // Crear usuarios
        int cantidad = leerEntero("¿Cuántos usuarios desea crear? ");
        scanner.nextLine();

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- Usuario " + (i + 1) + " ---");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            
            Observer usuario = new Usuario(nombre, email);
            sistema.agregarObservador(usuario);
        }

        System.out.println("\n✅ Total de observadores suscritos: " + sistema.getCantidadObservadores());

        // Enviar notificaciones
        String continuar = "s";
        while (continuar.equalsIgnoreCase("s")) {
            System.out.print("\nIngrese mensaje a notificar: ");
            String mensaje = scanner.nextLine();
            sistema.notificarObservadores(mensaje);

            System.out.print("\n¿Desea enviar otra notificación? (s/n): ");
            continuar = scanner.nextLine();
        }
    }

    /**
     * Demuestra el patrón Bridge
     */
    private static void probarBridge() {
        System.out.println("\n>>> PATRÓN BRIDGE <<<");
        System.out.println("Separación entre tipos de notificación y métodos de envío\n");

        // Crear implementadores
        ImplementadorEnvio envioEmail = new EnvioEmail();
        ImplementadorEnvio envioSMS = new EnvioSMS();
        ImplementadorEnvio envioPush = new EnvioPush();

        // Seleccionar tipo de notificación
        System.out.println("Seleccione el tipo de notificación:");
        System.out.println("1. Urgente");
        System.out.println("2. Informativa");
        System.out.println("3. Promocional");
        int tipoOp = leerEntero("Opción: ");
        scanner.nextLine();

        TipoNotificacion tipo = switch (tipoOp) {
            case 1 -> TipoNotificacion.URGENTE;
            case 2 -> TipoNotificacion.INFORMATIVA;
            case 3 -> TipoNotificacion.PROMOCIONAL;
            default -> {
                System.out.println("Opción inválida, usando Informativa por defecto");
                yield TipoNotificacion.INFORMATIVA;
            }
        };

        // Seleccionar método de envío
        System.out.println("\nSeleccione el método de envío:");
        System.out.println("1. Email");
        System.out.println("2. SMS");
        System.out.println("3. Push Notification");
        int metodoOp = leerEntero("Opción: ");
        scanner.nextLine();

        ImplementadorEnvio metodo = switch (metodoOp) {
            case 1 -> envioEmail;
            case 2 -> envioSMS;
            case 3 -> envioPush;
            default -> {
                System.out.println("Opción inválida, usando Email por defecto");
                yield envioEmail;
            }
        };

        // Crear notificación usando Factory
        System.out.print("\nIngrese el mensaje: ");
        String mensaje = scanner.nextLine();
        System.out.print("Ingrese el destinatario: ");
        String destinatario = scanner.nextLine();

        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo, metodo, mensaje);
        notificacion.enviar(destinatario);

        // Demostrar flexibilidad del Bridge
        System.out.print("\n¿Desea cambiar el método de envío? (s/n): ");
        if (scanner.nextLine().equalsIgnoreCase("s")) {
            System.out.println("\nSeleccione nuevo método:");
            System.out.println("1. Email  2. SMS  3. Push");
            int nuevoMetodo = leerEntero("Opción: ");
            scanner.nextLine();

            ImplementadorEnvio nuevo = switch (nuevoMetodo) {
                case 1 -> envioEmail;
                case 2 -> envioSMS;
                case 3 -> envioPush;
                default -> envioEmail;
            };

            notificacion.setImplementadorEnvio(nuevo);
            System.out.print("Nuevo destinatario: ");
            String nuevoDest = scanner.nextLine();
            notificacion.enviar(nuevoDest);
        }
    }

    /**
     * Demuestra el patrón Factory Method
     */
    private static void probarFactory() {
        System.out.println("\n>>> PATRÓN FACTORY METHOD <<<");
        System.out.println("Creación de diferentes tipos de notificaciones\n");

        // Crear implementadores
        ImplementadorEnvio envioEmail = new EnvioEmail();
        ImplementadorEnvio envioSMS = new EnvioSMS();
        ImplementadorEnvio envioPush = new EnvioPush();

        System.out.println("Tipos de notificación disponibles:");
        System.out.println("1. URGENTE");
        System.out.println("2. INFORMATIVA");
        System.out.println("3. PROMOCIONAL");

        int cantidad = leerEntero("\n¿Cuántas notificaciones desea crear? ");
        scanner.nextLine();

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- Notificación " + (i + 1) + " ---");
            
            System.out.print("Tipo (1-3): ");
            int tipoOp = leerEntero("");
            scanner.nextLine();

            TipoNotificacion tipo = switch (tipoOp) {
                case 1 -> TipoNotificacion.URGENTE;
                case 2 -> TipoNotificacion.INFORMATIVA;
                case 3 -> TipoNotificacion.PROMOCIONAL;
                default -> TipoNotificacion.INFORMATIVA;
            };

            System.out.print("Método de envío (1=Email, 2=SMS, 3=Push): ");
            int metodoOp = leerEntero("");
            scanner.nextLine();

            ImplementadorEnvio metodo = switch (metodoOp) {
                case 1 -> envioEmail;
                case 2 -> envioSMS;
                case 3 -> envioPush;
                default -> envioEmail;
            };

            System.out.print("Mensaje: ");
            String mensaje = scanner.nextLine();
            System.out.print("Destinatario: ");
            String destinatario = scanner.nextLine();

            Notificacion notif = NotificacionFactory.crearNotificacion(tipo, metodo, mensaje);
            notif.enviar(destinatario);
        }

        System.out.println("\n✅ Todas las notificaciones fueron creadas usando Factory Method");
    }

    /**
     * Demuestra la integración de los tres patrones
     */
    private static void probarIntegrado() {
        System.out.println("\n>>> INTEGRACIÓN COMPLETA <<<");
        System.out.println("Combinando Observer, Bridge y Factory Method\n");

        // Observer: Crear sistema de notificaciones
        Observable sistema = new Observable();
        
        System.out.println("--- Configuración del Sistema Observer ---");
        int cantidadUsuarios = leerEntero("¿Cuántos usuarios suscribir? ");
        scanner.nextLine();

        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println("\nUsuario " + (i + 1) + ":");
            System.out.print("  Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("  Email: ");
            String email = scanner.nextLine();
            sistema.agregarObservador(new Usuario(nombre, email));
        }

        // Factory + Bridge: Crear notificaciones
        System.out.println("\n--- Creación de Notificaciones (Factory + Bridge) ---");
        ImplementadorEnvio envioEmail = new EnvioEmail();
        ImplementadorEnvio envioSMS = new EnvioSMS();
        ImplementadorEnvio envioPush = new EnvioPush();

        System.out.print("Tipo de notificación (1=Urgente, 2=Informativa, 3=Promocional): ");
        int tipoOp = leerEntero("");
        scanner.nextLine();

        TipoNotificacion tipo = switch (tipoOp) {
            case 1 -> TipoNotificacion.URGENTE;
            case 2 -> TipoNotificacion.INFORMATIVA;
            case 3 -> TipoNotificacion.PROMOCIONAL;
            default -> TipoNotificacion.INFORMATIVA;
        };

        System.out.print("Método de envío (1=Email, 2=SMS, 3=Push): ");
        int metodoOp = leerEntero("");
        scanner.nextLine();

        ImplementadorEnvio metodo = switch (metodoOp) {
            case 1 -> envioEmail;
            case 2 -> envioSMS;
            case 3 -> envioPush;
            default -> envioEmail;
        };

        System.out.print("Mensaje: ");
        String mensaje = scanner.nextLine();

        // Crear usando Factory
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo, metodo, mensaje);
        
        System.out.print("Destinatario para envío directo (Bridge): ");
        String destinatario = scanner.nextLine();
        notificacion.enviar(destinatario);

        // Notificar a observadores
        System.out.print("\n¿Desea notificar a todos los observadores? (s/n): ");
        if (scanner.nextLine().equalsIgnoreCase("s")) {
            sistema.notificarObservadores(mensaje);
        }

        System.out.println("\n✅ Integración completada:");
        System.out.println("   - Observer: " + sistema.getCantidadObservadores() + " usuarios suscritos");
        System.out.println("   - Bridge: Notificación enviada por " + metodo.getMetodoEnvio());
        System.out.println("   - Factory: Tipo " + tipo + " creado");
    }

    /**
     * Lee un entero de la entrada estándar
     */
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor ingrese un número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
