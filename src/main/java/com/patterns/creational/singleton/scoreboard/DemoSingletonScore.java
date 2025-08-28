package com.patterns.creational.singleton.scoreboard;

/**
 * Clase demo para demostrar el patrón Singleton con ScoreBoard
 */
public class DemoSingletonScore {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN SINGLETON CON SCOREBOARD ===\n");

        // Obtener la primera instancia
        System.out.println("Obteniendo primera instancia de ScoreBoard...");
        ScoreBoard scoreBoard1 = ScoreBoard.getInstance();
        System.out.println();

        // Obtener la segunda instancia
        System.out.println("Obteniendo segunda instancia de ScoreBoard...");
        ScoreBoard scoreBoard2 = ScoreBoard.getInstance();
        System.out.println();

        // Verificar que ambas variables apuntan a la misma instancia
        System.out.println("Verificando que ambas variables apuntan a la misma instancia:");
        System.out.println("scoreBoard1 == scoreBoard2: " + (scoreBoard1 == scoreBoard2));
        System.out.println();

        // Agregar puntos usando la primera variable
        System.out.println("Agregando puntos usando la primera variable:");
        scoreBoard1.addPoints(100);
        System.out.println();

        // Agregar puntos usando la segunda variable
        System.out.println("Agregando puntos usando la segunda variable:");
        scoreBoard2.addPoints(50);
        System.out.println();

        // Mostrar el estado usando cualquiera de las dos variables
        System.out.println("Mostrando estado usando la primera variable:");
        scoreBoard1.displayScore();
        System.out.println();

        System.out.println("Mostrando estado usando la segunda variable:");
        scoreBoard2.displayScore();
        System.out.println();

        // Verificar que los puntos son los mismos en ambas instancias
        System.out.println("Verificando consistencia:");
        System.out.println("Puntos en scoreBoard1: " + scoreBoard1.getPoints());
        System.out.println("Puntos en scoreBoard2: " + scoreBoard2.getPoints());
        System.out.println("¿Son iguales? " + (scoreBoard1.getPoints() == scoreBoard2.getPoints()));
        System.out.println();

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
