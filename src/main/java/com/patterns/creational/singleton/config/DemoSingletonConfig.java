package com.patterns.creational.singleton.config;

/**
 * Clase demo para demostrar el patrón Singleton thread-safe con
 * ConfigurationManager
 */
public class DemoSingletonConfig {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN SINGLETON THREAD-SAFE CON CONFIGURATIONMANAGER ===\n");

        // Obtener la instancia principal
        ConfigurationManager configManager = ConfigurationManager.getInstance();
        System.out.println("Instancia principal obtenida.");
        System.out.println();

        // Mostrar configuración inicial
        System.out.println("Configuración inicial:");
        configManager.displayConfiguration();
        System.out.println();

        // Crear y ejecutar hilos para demostrar thread-safety
        System.out.println("Creando hilos para demostrar thread-safety...");

        Thread thread1 = new Thread(() -> {
            ConfigurationManager config = ConfigurationManager.getInstance();
            System.out.println("Hilo 1 - Obtuvo instancia: " + config);

            // Modificar una propiedad
            config.setProperty("app.name", "Aplicación Modificada por Hilo 1");

            // Leer otra propiedad
            String version = config.getProperty("app.version");
            System.out.println("Hilo 1 - Leyó app.version: " + version);

            // Verificar que es la misma instancia
            System.out.println("Hilo 1 - ¿Misma instancia que principal? " + (config == configManager));
        });

        Thread thread2 = new Thread(() -> {
            ConfigurationManager config = ConfigurationManager.getInstance();
            System.out.println("Hilo 2 - Obtuvo instancia: " + config);

            // Modificar una propiedad diferente
            config.setProperty("server.port", "9090");

            // Leer otra propiedad
            String logLevel = config.getProperty("log.level");
            System.out.println("Hilo 2 - Leyó log.level: " + logLevel);

            // Verificar que es la misma instancia
            System.out.println("Hilo 2 - ¿Misma instancia que principal? " + (config == configManager));
        });

        // Iniciar los hilos
        thread1.start();
        thread2.start();

        // Esperar a que los hilos terminen
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Error al esperar hilos: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Configuración final después de las modificaciones de los hilos:");
        configManager.displayConfiguration();
        System.out.println();

        // Verificar consistencia
        System.out.println("=== VERIFICACIÓN DE CONSISTENCIA ===");
        System.out.println("Número total de propiedades: " + configManager.getConfigurationSize());
        System.out.println("app.name: " + configManager.getProperty("app.name"));
        System.out.println("server.port: " + configManager.getProperty("server.port"));
        System.out.println();

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
