# Patrones de Diseño - Elida Cubaque

Este proyecto demuestra la implementación de tres patrones de diseño en Java:

1. **Patrón Observer** (Patrón de Comportamiento)
2. **Patrón Bridge** (Patrón Estructural)
3. **Patrón Factory Method** (Patrón Creacional)

## Estructura del Proyecto

```
src/
├── Main.java                    # Clase principal que demuestra los patrones
├── observer/                    # Patrón Observer
│   ├── Observable.java         # Clase observable que notifica cambios
│   ├── Observer.java           # Interfaz del observador
│   └── Usuario.java            # Implementación concreta de Observer
├── bridge/                      # Patrón Bridge
│   ├── ImplementadorEnvio.java # Interfaz del implementador
│   ├── EnvioEmail.java         # Implementación: envío por email
│   ├── EnvioSMS.java           # Implementación: envío por SMS
│   ├── EnvioPush.java          # Implementación: envío por push
│   ├── Notificacion.java       # Abstracción
│   ├── NotificacionUrgente.java
│   ├── NotificacionInformativa.java
│   └── NotificacionPromocional.java
└── factory/                     # Patrón Factory Method
    └── NotificacionFactory.java # Factory para crear notificaciones
```

## Patrones Implementados

### 1. Patrón Observer

El patrón Observer permite que un objeto (Observable) notifique a múltiples objetos (Observers) sobre cambios en su estado.

**Componentes:**
- `Observable`: Mantiene una lista de observadores y los notifica cuando hay cambios
- `Observer`: Interfaz que define el método `actualizar()`
- `Usuario`: Implementación concreta que recibe y procesa notificaciones

**Ventajas:**
- Desacoplamiento entre el sujeto y los observadores
- Permite agregar o quitar observadores dinámicamente
- Principio de abierto/cerrado: fácil agregar nuevos tipos de observadores

### 2. Patrón Bridge

El patrón Bridge separa la abstracción (tipos de notificación) de su implementación (métodos de envío), permitiendo que ambas varíen independientemente.

**Componentes:**
- `Notificacion`: Abstracción que define los tipos de notificación
- `ImplementadorEnvio`: Interfaz que define los métodos de envío
- Implementaciones concretas: `EnvioEmail`, `EnvioSMS`, `EnvioPush`
- Tipos de notificación: `NotificacionUrgente`, `NotificacionInformativa`, `NotificacionPromocional`

**Ventajas:**
- Permite cambiar el método de envío en tiempo de ejecución
- Evita la explosión de clases (sin Bridge necesitaríamos 3 tipos × 3 métodos = 9 clases)
- Facilita agregar nuevos tipos o métodos sin modificar código existente

### 3. Patrón Factory Method

El patrón Factory Method proporciona una interfaz para crear objetos sin especificar exactamente qué clase se instanciará.

**Componentes:**
- `NotificacionFactory`: Factory que crea diferentes tipos de notificaciones
- `TipoNotificacion`: Enum que define los tipos disponibles

**Ventajas:**
- Encapsula la lógica de creación de objetos
- Facilita agregar nuevos tipos sin modificar el código cliente
- Centraliza la creación de objetos relacionados


## Uso del Programa

El programa es **interactivo** y presenta un menú principal con las siguientes opciones:

### Menú Principal
1. **Probar Patrón Observer**: Permite crear usuarios y enviarles notificaciones
2. **Probar Patrón Bridge**: Crea notificaciones y permite elegir el método de envío
3. **Probar Patrón Factory Method**: Crea diferentes tipos de notificaciones usando el factory
4. **Probar Integración Completa**: Combina los tres patrones en un flujo interactivo
0. **Salir**: Termina el programa

### Ejemplo de Uso Interactivo

```
=== MENÚ PRINCIPAL ===
1. Probar Patrón Observer
2. Probar Patrón Bridge
3. Probar Patrón Factory Method
4. Probar Integración Completa
0. Salir
Seleccione una opción: 1

>>> PATRÓN OBSERVER <<<
¿Cuántos usuarios desea crear? 2

--- Usuario 1 ---
Nombre: Juan Pérez
Email: juan@email.com
Observador agregado: Juan Pérez

--- Usuario 2 ---
Nombre: María García
Email: maria@email.com
Observador agregado: María García

✅ Total de observadores suscritos: 2

Ingrese mensaje a notificar: Sistema actualizado exitosamente
[Notificaciones enviadas...]
```

### Características Interactivas

- **Entrada de datos personalizada**: El usuario puede crear sus propios usuarios, mensajes y destinatarios
- **Menú navegable**: Permite probar cada patrón de forma independiente
- **Validación de entrada**: El programa valida que se ingresen números cuando es necesario
- **Flexibilidad**: Permite cambiar métodos de envío dinámicamente (Bridge)
- **Integración**: Opción para ver cómo trabajan juntos los tres patrones

## Autor

Elida Cubaque
