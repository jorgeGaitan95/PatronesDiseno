package com.patterns;

import com.patterns.creational.builder.pizza.DemoBuilderPizza;
import com.patterns.creational.builder.personaje.DemoBuilderPersonaje;
import com.patterns.creational.factorymethod.logistica.DemoFactoryLogistica;
import com.patterns.creational.factorymethod.pagos.DemoFactoryPagos;
import com.patterns.creational.singleton.scoreboard.DemoSingletonScore;
import com.patterns.creational.singleton.config.DemoSingletonConfig;
import com.patterns.creational.prototype.documento.DemoPrototype;

/**
 * Clase principal que ejecuta todas las demostraciones de patrones de diseño
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  PATRONES DE DISEÑO - DEMOSTRACIONES");
        System.out.println("==========================================");
        System.out.println();

        // Ejecutar todas las demostraciones
        ejecutarPatronBuilder();
        ejecutarPatronFactoryMethod();
        ejecutarPatronSingleton();
        ejecutarPatronPrototype();

        System.out.println("==========================================");
        System.out.println("  TODAS LAS DEMOSTRACIONES COMPLETADAS");
        System.out.println("==========================================");
    }

    /**
     * Ejecuta las demostraciones del patrón Builder
     */
    private static void ejecutarPatronBuilder() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PATRÓN BUILDER");
        System.out.println("=".repeat(50));

        System.out.println("\n--- Ejemplo de Pizza ---");
        DemoBuilderPizza.main(new String[] {});

        System.out.println("\n--- Ejemplo de Personaje RPG ---");
        DemoBuilderPersonaje.main(new String[] {});
    }

    /**
     * Ejecuta las demostraciones del patrón Factory Method
     */
    private static void ejecutarPatronFactoryMethod() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PATRÓN FACTORY METHOD");
        System.out.println("=".repeat(50));

        System.out.println("\n--- Ejemplo de Logística ---");
        DemoFactoryLogistica.main(new String[] {});

        System.out.println("\n--- Ejemplo de Métodos de Pago ---");
        DemoFactoryPagos.main(new String[] {});
    }

    /**
     * Ejecuta las demostraciones del patrón Singleton
     */
    private static void ejecutarPatronSingleton() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PATRÓN SINGLETON");
        System.out.println("=".repeat(50));

        System.out.println("\n--- Ejemplo de ScoreBoard ---");
        DemoSingletonScore.main(new String[] {});

        System.out.println("\n--- Ejemplo de ConfigurationManager (Thread-Safe) ---");
        DemoSingletonConfig.main(new String[] {});
    }

    /**
     * Ejecuta las demostraciones del patrón Prototype
     */
    private static void ejecutarPatronPrototype() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PATRÓN PROTOTYPE");
        System.out.println("=".repeat(50));

        System.out.println("\n--- Ejemplo de Documento ---");
        DemoPrototype.main(new String[] {});
    }
}
