package com.patterns.creational.singleton.config;

import java.util.HashMap;
import java.util.Map;

/**
 * Clase ConfigurationManager que implementa el patrón Singleton thread-safe
 */
public class ConfigurationManager {

    // Instancia volatile para thread-safety
    private static volatile ConfigurationManager instance;

    // Configuración almacenada en un Map
    private final Map<String, String> configuration;

    /**
     * Constructor privado que simula la carga de configuración
     */
    private ConfigurationManager() {
        this.configuration = new HashMap<>();
        // Cargar configuración por defecto
        loadDefaultConfiguration();
        System.out.println("ConfigurationManager inicializado con configuración por defecto.");
    }

    /**
     * Método thread-safe que implementa double-checked locking
     * 
     * @return La única instancia de ConfigurationManager
     */
    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    /**
     * Método para obtener una propiedad de configuración
     * 
     * @param key La clave de la propiedad
     * @return El valor de la propiedad, o null si no existe
     */
    public String getProperty(String key) {
        return configuration.get(key);
    }

    /**
     * Método synchronized para establecer una propiedad de configuración
     * 
     * @param key   La clave de la propiedad
     * @param value El valor de la propiedad
     */
    public synchronized void setProperty(String key, String value) {
        configuration.put(key, value);
        System.out.println("Propiedad '" + key + "' establecida a: '" + value + "'");
    }

    /**
     * Método para cargar configuración por defecto
     */
    private void loadDefaultConfiguration() {
        configuration.put("app.name", "Mi Aplicación");
        configuration.put("app.version", "1.0.0");
        configuration.put("database.url", "jdbc:mysql://localhost:3306/mydb");
        configuration.put("database.user", "admin");
        configuration.put("database.password", "password");
        configuration.put("server.port", "8080");
        configuration.put("log.level", "INFO");
    }

    /**
     * Método para mostrar toda la configuración actual
     */
    public void displayConfiguration() {
        System.out.println("=== CONFIGURACIÓN ACTUAL ===");
        configuration.forEach((key, value) -> System.out.println(key + " = " + value));
        System.out.println("============================");
    }

    /**
     * Método para obtener el número de propiedades configuradas
     * 
     * @return El número de propiedades
     */
    public int getConfigurationSize() {
        return configuration.size();
    }
}
