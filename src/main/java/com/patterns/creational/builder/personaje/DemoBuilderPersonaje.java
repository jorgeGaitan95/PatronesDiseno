package com.patterns.creational.builder.personaje;

import java.util.Arrays;
import java.util.List;

/**
 * Clase demo para demostrar el patrón Builder con Personajes de RPG
 */
public class DemoBuilderPersonaje {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN BUILDER CON PERSONAJES DE RPG ===\n");

        // Crear un Guerrero con arma y armadura
        Personaje guerrero = new PersonajeBuilder("Aragorn", "Guerrero")
                .withStrength(18)
                .withDexterity(14)
                .withIntelligence(12)
                .withWeapon("Espada Larga")
                .withArmor("Armadura de Malla")
                .withSkills(Arrays.asList("Combate con Espada", "Defensa", "Liderazgo"))
                .build();

        System.out.println("Guerrero:");
        System.out.println(guerrero);
        System.out.println();

        // Crear un Mago con alta inteligencia y hechizos
        List<String> hechizos = Arrays.asList(
                "Bola de Fuego",
                "Escudo Mágico",
                "Teletransporte",
                "Invisibilidad");

        Personaje mago = new PersonajeBuilder("Gandalf", "Mago")
                .withStrength(8)
                .withDexterity(12)
                .withIntelligence(20)
                .withWeapon("Bastón Mágico")
                .withArmor("Túnica Mágica")
                .withSkills(hechizos)
                .build();

        System.out.println("Mago:");
        System.out.println(mago);
        System.out.println();

        // Crear un Arquero con alta destreza
        Personaje arquero = new PersonajeBuilder("Legolas", "Arquero")
                .withStrength(12)
                .withDexterity(20)
                .withIntelligence(14)
                .withWeapon("Arco Largo")
                .withArmor("Armadura de Cuero")
                .withSkills(Arrays.asList("Tiro con Arco", "Sigilo", "Percepción"))
                .build();

        System.out.println("Arquero:");
        System.out.println(arquero);
        System.out.println();

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
