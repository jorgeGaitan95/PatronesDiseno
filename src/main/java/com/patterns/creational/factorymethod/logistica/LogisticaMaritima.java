package com.patterns.creational.factorymethod.logistica;

/**
 * Clase concreta que implementa la logística marítima
 */
public class LogisticaMaritima extends Logistica {

    @Override
    protected Transporte crearTransporte() {
        return new Barco();
    }
}
