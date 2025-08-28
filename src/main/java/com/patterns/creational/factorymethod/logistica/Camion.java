package com.patterns.creational.factorymethod.logistica;

/**
 * Clase concreta que implementa el transporte por camión
 */
public class Camion implements Transporte {

    @Override
    public void entregar() {
        System.out.println("Entregando por carretera en un camión.");
    }
}
