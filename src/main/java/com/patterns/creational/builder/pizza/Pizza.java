package com.patterns.creational.builder.pizza;

import com.patterns.creational.builder.pizza.PizzaBuilder;

/**
 * Clase Pizza que utiliza el patrón Builder para su construcción
 */
public class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private String sauce;

    /**
     * Constructor público que acepta un PizzaBuilder
     * 
     * @param builder El builder con la configuración de la pizza
     */
    public Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.sauce = builder.sauce;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "size='" + size + '\'' +
                ", cheese=" + cheese +
                ", pepperoni=" + pepperoni +
                ", sauce='" + sauce + '\'' +
                '}';
    }
}
