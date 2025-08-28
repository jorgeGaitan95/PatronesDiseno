# Patrones de Diseño en Java

Este proyecto implementa ejemplos prácticos de los patrones de diseño creacionales más importantes en Java. Cada patrón incluye ejemplos completos y ejercicios prácticos con código limpio, bien comentado y organizado.

## Estructura del Proyecto

```
src/main/java/com/patterns/
├── Main.java                                    # Clase principal que ejecuta todas las demostraciones
├── creational/
│   ├── builder/                                 # Patrón Builder
│   │   ├── pizza/                               # Ejemplo de Pizza
│   │   │   ├── Pizza.java                      # Clase Pizza
│   │   │   ├── PizzaBuilder.java               # Clase Builder para Pizza
│   │   │   └── DemoBuilderPizza.java           # Demo del patrón Builder con Pizza
│   │   └── personaje/                           # Ejemplo de Personaje RPG
│   │       ├── Personaje.java                  # Clase Personaje
│   │       ├── PersonajeBuilder.java           # Clase Builder para Personaje
│   │       └── DemoBuilderPersonaje.java       # Demo del patrón Builder con Personajes RPG
│   ├── factorymethod/                          # Patrón Factory Method
│   │   ├── logistica/                           # Ejemplo de Logística
│   │   │   ├── Transporte.java                 # Interfaz para medios de transporte
│   │   │   ├── Camion.java                     # Implementación de transporte por camión
│   │   │   ├── Barco.java                      # Implementación de transporte por barco
│   │   │   ├── Logistica.java                  # Clase abstracta para logística
│   │   │   ├── LogisticaCarretera.java         # Logística por carretera
│   │   │   ├── LogisticaMaritima.java          # Logística marítima
│   │   │   └── DemoFactoryLogistica.java       # Demo del patrón Factory Method con logística
│   │   └── pagos/                               # Ejemplo de Métodos de Pago
│   │       ├── MetodoPago.java                 # Interfaz para métodos de pago
│   │       ├── PagoTarjetaCredito.java         # Pago con tarjeta de crédito
│   │       ├── PagoPayPal.java                 # Pago con PayPal
│   │       ├── PagoTransferencia.java          # Pago por transferencia
│   │       ├── ProcesadorPagoFactory.java      # Fábrica de métodos de pago
│   │       └── DemoFactoryPagos.java           # Demo del patrón Factory Method con pagos
│   ├── singleton/                              # Patrón Singleton
│   │   ├── scoreboard/                          # Ejemplo de ScoreBoard
│   │   │   ├── ScoreBoard.java                 # Singleton simple para marcador
│   │   │   └── DemoSingletonScore.java         # Demo del patrón Singleton con ScoreBoard
│   │   └── config/                              # Ejemplo de ConfigurationManager
│   │       ├── ConfigurationManager.java       # Singleton thread-safe para configuración
│   │       └── DemoSingletonConfig.java        # Demo del patrón Singleton thread-safe
│   └── prototype/                              # Patrón Prototype
│       └── documento/                           # Ejemplo de Documento
│           ├── Documento.java                  # Clase Documento con clonación
│           └── DemoPrototype.java              # Demo del patrón Prototype
```

## Patrones Implementados

### 1. Patrón Builder

**Propósito**: Construir objetos complejos paso a paso, permitiendo construir diferentes representaciones usando el mismo código de construcción.

**Ejemplos implementados**:
- **Pizza**: Construcción de pizzas con diferentes ingredientes y tamaños
- **Personaje RPG**: Creación de personajes de juego con atributos opcionales

**Características**:
- Métodos fluidos (method chaining)
- Separación entre construcción y representación
- Control sobre el proceso de construcción

### 2. Patrón Factory Method

**Propósito**: Definir una interfaz para crear objetos, pero dejar que las subclases decidan qué clase instanciar.

**Ejemplos implementados**:
- **Logística**: Sistema de entrega con diferentes medios de transporte
- **Métodos de Pago**: Procesamiento de pagos con diferentes métodos

**Características**:
- Delegación de la creación a subclases
- Encapsulación de la lógica de creación
- Flexibilidad en la creación de objetos

### 3. Patrón Singleton

**Propósito**: Asegurar que una clase tenga solo una instancia y proporcionar un punto de acceso global a ella.

**Ejemplos implementados**:
- **ScoreBoard**: Marcador simple con inicialización perezosa
- **ConfigurationManager**: Gestor de configuración thread-safe con double-checked locking

**Características**:
- Instancia única garantizada
- Acceso global controlado
- Thread-safety (en ConfigurationManager)

### 4. Patrón Prototype

**Propósito**: Crear nuevos objetos clonando una instancia existente, conocida como prototipo.

**Ejemplos implementados**:
- **Documento**: Sistema de clonación de documentos

**Características**:
- Clonación de objetos existentes
- Reducción de costos de creación
- Flexibilidad en la creación de objetos

## Cómo Ejecutar

### Requisitos
- Java 24 o superior
- Maven (opcional, para gestión de dependencias)

### Ejecución

1. **Compilar el proyecto**:
   ```bash
   javac -d target/classes src/main/java/com/patterns/**/*.java
   ```

2. **Ejecutar la clase principal**:
   ```bash
   java -cp target/classes com.patterns.Main
   ```

3. **Ejecutar demostraciones individuales**:
   ```bash
   # Patrón Builder
   java -cp target/classes com.patterns.creational.builder.pizza.DemoBuilderPizza
   java -cp target/classes com.patterns.creational.builder.personaje.DemoBuilderPersonaje
   
   # Patrón Factory Method
   java -cp target/classes com.patterns.creational.factorymethod.logistica.DemoFactoryLogistica
   java -cp target/classes com.patterns.creational.factorymethod.pagos.DemoFactoryPagos
   
   # Patrón Singleton
   java -cp target/classes com.patterns.creational.singleton.scoreboard.DemoSingletonScore
   java -cp target/classes com.patterns.creational.singleton.config.DemoSingletonConfig
   
   # Patrón Prototype
   java -cp target/classes com.patterns.creational.prototype.documento.DemoPrototype
   ```

### Con Maven

```bash
# Compilar
mvn compile

# Ejecutar
mvn exec:java -Dexec.mainClass="com.patterns.Main"
```

## Características del Código

- **Código limpio**: Siguiendo principios de Clean Code
- **Documentación completa**: JavaDoc en todas las clases y métodos
- **Organización lógica**: Estructura de paquetes clara
- **Ejemplos prácticos**: Casos de uso realistas
- **Thread-safety**: Implementación segura para entornos concurrentes
- **Manejo de errores**: Gestión adecuada de excepciones

## Aprendizaje

Cada patrón incluye:
- Implementación completa del patrón
- Ejemplos prácticos y realistas
- Demostraciones interactivas
- Comentarios explicativos
- Casos de uso específicos

Este proyecto es ideal para:
- Aprender patrones de diseño creacionales
- Entender cuándo y cómo aplicar cada patrón
- Ver ejemplos de implementación en Java
- Practicar con casos de uso reales

## Contribuciones

Las contribuciones son bienvenidas. Por favor:
1. Mantén el estilo de código existente
2. Añade documentación JavaDoc
3. Incluye ejemplos prácticos
4. Prueba tu código antes de contribuir
