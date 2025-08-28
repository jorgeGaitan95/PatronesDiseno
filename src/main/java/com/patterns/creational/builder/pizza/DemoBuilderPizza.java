package com.patterns.creational.builder.pizza;

/**
 * Clase demo para demostrar el patrón Builder con Pizza
 */
public class DemoBuilderPizza {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN BUILDER CON PIZZA ===\n");

        // Crear una pizza con queso y pepperoni
        Pizza pizza1 = new PizzaBuilder("Grande")
                .withCheese()
                .withPepperoni()
                .withSauce("tomato")
                .build();

        System.out.println("Pizza 1 (Clásica):");
        System.out.println(pizza1);
        System.out.println();

        // Crear una pizza vegetariana con salsa pesto
        Pizza pizza2 = new PizzaBuilder("Mediana")
                .withCheese()
                .withSauce("pesto")
                .build();

        System.out.println("Pizza 2 (Vegetariana):");
        System.out.println(pizza2);
        System.out.println();

        // Crear una pizza personalizada
        Pizza pizza3 = new PizzaBuilder("Familiar")
                .withCheese()
                .withPepperoni()
                .withSauce("barbecue")
                .build();

        System.out.println("Pizza 3 (Personalizada):");
        System.out.println(pizza3);
        System.out.println();

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
