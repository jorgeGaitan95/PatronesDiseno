package com.patterns.creational.factorymethod.logistica;

/**
 * Clase concreta que implementa la logística por carretera
 */
public class LogisticaCarretera extends Logistica {

    @Override
    protected Transporte crearTransporte() {
        return new Camion();
    }
}
