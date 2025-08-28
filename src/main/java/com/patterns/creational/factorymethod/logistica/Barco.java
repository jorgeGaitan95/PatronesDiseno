package com.patterns.creational.factorymethod.logistica;

/**
 * Clase concreta que implementa el transporte por barco
 */
public class Barco implements Transporte {

    @Override
    public void entregar() {
        System.out.println("Entregando por mar en un barco.");
    }
}
