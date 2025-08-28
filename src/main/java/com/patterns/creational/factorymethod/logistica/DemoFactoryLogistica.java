package com.patterns.creational.factorymethod.logistica;

/**
 * Clase demo para demostrar el patrón Factory Method con logística
 */
public class DemoFactoryLogistica {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN FACTORY METHOD CON LOGÍSTICA ===\n");

        // Crear instancia de logística por carretera
        Logistica logisticaCarretera = new LogisticaCarretera();
        System.out.println("Logística por Carretera:");
        logisticaCarretera.planificarEntrega();
        System.out.println();

        // Crear instancia de logística marítima
        Logistica logisticaMaritima = new LogisticaMaritima();
        System.out.println("Logística Marítima:");
        logisticaMaritima.planificarEntrega();
        System.out.println();

        // Demostrar que cada tipo de logística utiliza su transporte específico
        System.out.println("=== RESUMEN ===");
        System.out.println("Cada tipo de logística utiliza su transporte específico:");
        System.out.println("- LogisticaCarretera -> Camion");
        System.out.println("- LogisticaMaritima -> Barco");
        System.out.println();

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
