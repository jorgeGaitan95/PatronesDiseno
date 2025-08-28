package com.patterns.creational.builder.pizza;

/**
 * Clase Builder para Pizza
 */
public class PizzaBuilder {
    String size;
    boolean cheese = false;
    boolean pepperoni = false;
    String sauce = "tomato";

    /**
     * Constructor público que acepta los parámetros obligatorios
     * 
     * @param size El tamaño de la pizza
     */
    public PizzaBuilder(String size) {
        this.size = size;
    }

    /**
     * Método fluido para agregar queso
     * 
     * @return this para encadenamiento de métodos
     */
    public PizzaBuilder withCheese() {
        this.cheese = true;
        return this;
    }

    /**
     * Método fluido para agregar pepperoni
     * 
     * @return this para encadenamiento de métodos
     */
    public PizzaBuilder withPepperoni() {
        this.pepperoni = true;
        return this;
    }

    /**
     * Método fluido para especificar la salsa
     * 
     * @param sauce El tipo de salsa
     * @return this para encadenamiento de métodos
     */
    public PizzaBuilder withSauce(String sauce) {
        this.sauce = sauce;
        return this;
    }

    /**
     * Método build que crea y devuelve una nueva instancia de Pizza
     * 
     * @return Nueva instancia de Pizza
     */
    public Pizza build() {
        return new Pizza(this);
    }
}
