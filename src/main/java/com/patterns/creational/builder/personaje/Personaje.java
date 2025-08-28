package com.patterns.creational.builder.personaje;

import java.util.List;

/**
 * Clase Personaje que utiliza el patrón Builder para su construcción
 */
public class Personaje {
    // Atributos obligatorios
    private String name;
    private String rpgClass;

    // Atributos opcionales
    private int strength;
    private int dexterity;
    private int intelligence;
    private String weapon;
    private String armor;
    private List<String> skills;

    /**
     * Constructor público que acepta un PersonajeBuilder
     * 
     * @param builder El builder con la configuración del personaje
     */
    public Personaje(PersonajeBuilder builder) {
        this.name = builder.name;
        this.rpgClass = builder.rpgClass;
        this.strength = builder.strength;
        this.dexterity = builder.dexterity;
        this.intelligence = builder.intelligence;
        this.weapon = builder.weapon;
        this.armor = builder.armor;
        this.skills = builder.skills;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Personaje{");
        sb.append("name='").append(name).append('\'');
        sb.append(", rpgClass='").append(rpgClass).append('\'');
        sb.append(", strength=").append(strength);
        sb.append(", dexterity=").append(dexterity);
        sb.append(", intelligence=").append(intelligence);
        sb.append(", weapon='").append(weapon).append('\'');
        sb.append(", armor='").append(armor).append('\'');
        sb.append(", skills=").append(skills);
        sb.append('}');
        return sb.toString();
    }
}
