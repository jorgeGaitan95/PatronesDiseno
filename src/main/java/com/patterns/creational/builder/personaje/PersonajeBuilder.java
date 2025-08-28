package com.patterns.creational.builder.personaje;

import java.util.List;

/**
 * Clase Builder para Personaje
 */
public class PersonajeBuilder {
    // Atributos obligatorios
    String name;
    String rpgClass;

    // Atributos opcionales con valores por defecto
    int strength = 10;
    int dexterity = 10;
    int intelligence = 10;
    String weapon = "Sin arma";
    String armor = "Sin armadura";
    List<String> skills = List.of();

    /**
     * Constructor público que requiere los parámetros obligatorios
     * 
     * @param name     El nombre del personaje
     * @param rpgClass La clase del personaje
     */
    public PersonajeBuilder(String name, String rpgClass) {
        this.name = name;
        this.rpgClass = rpgClass;
    }

    /**
     * Método fluido para establecer la fuerza
     * 
     * @param strength Valor de fuerza
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withStrength(int strength) {
        this.strength = strength;
        return this;
    }

    /**
     * Método fluido para establecer la destreza
     * 
     * @param dexterity Valor de destreza
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withDexterity(int dexterity) {
        this.dexterity = dexterity;
        return this;
    }

    /**
     * Método fluido para establecer la inteligencia
     * 
     * @param intelligence Valor de inteligencia
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withIntelligence(int intelligence) {
        this.intelligence = intelligence;
        return this;
    }

    /**
     * Método fluido para establecer el arma
     * 
     * @param weapon El arma del personaje
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withWeapon(String weapon) {
        this.weapon = weapon;
        return this;
    }

    /**
     * Método fluido para establecer la armadura
     * 
     * @param armor La armadura del personaje
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withArmor(String armor) {
        this.armor = armor;
        return this;
    }

    /**
     * Método fluido para establecer las habilidades
     * 
     * @param skills Lista de habilidades
     * @return this para encadenamiento de métodos
     */
    public PersonajeBuilder withSkills(List<String> skills) {
        this.skills = skills;
        return this;
    }

    /**
     * Método build que crea y devuelve una nueva instancia de Personaje
     * 
     * @return Nueva instancia de Personaje
     */
    public Personaje build() {
        return new Personaje(this);
    }
}
