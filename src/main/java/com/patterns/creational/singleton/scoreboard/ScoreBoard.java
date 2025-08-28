package com.patterns.creational.singleton.scoreboard;

/**
 * Clase ScoreBoard que implementa el patrón Singleton
 */
public class ScoreBoard {

    // Instancia estática y privada
    private static ScoreBoard instance;

    // Atributo para los puntos
    private int points;

    /**
     * Constructor privado para evitar instanciación directa
     */
    private ScoreBoard() {
        this.points = 0;
        System.out.println("ScoreBoard inicializado con 0 puntos.");
    }

    /**
     * Método público y estático que implementa la inicialización perezosa
     * 
     * @return La única instancia de ScoreBoard
     */
    public static ScoreBoard getInstance() {
        if (instance == null) {
            instance = new ScoreBoard();
        }
        return instance;
    }

    /**
     * Método para agregar puntos
     * 
     * @param value Los puntos a agregar
     */
    public void addPoints(int value) {
        this.points += value;
        System.out.println("Puntos agregados: " + value + ". Total actual: " + this.points);
    }

    /**
     * Método para obtener los puntos actuales
     * 
     * @return Los puntos totales
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Método para mostrar el estado actual del marcador
     */
    public void displayScore() {
        System.out.println("=== SCOREBOARD ===");
        System.out.println("Puntos totales: " + this.points);
        System.out.println("=================");
    }
}
